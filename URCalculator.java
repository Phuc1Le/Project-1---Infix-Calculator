// Author identification:
// My favourite sport: soccer
import java.io.*;
import java.util.Scanner;
public class URCalculator{
    public URStack<String> st;
    public URQueue<String> q;
    public URArrayList<String> tokens;
    public URArrayList<String> post;
    public URCalculator(){
        st = new URStack<>();
        q = new URQueue<>();
        tokens = new URArrayList<>(); 
        post = new URArrayList<>();
    }
    public void split(String inf){
        StringBuilder buff = new StringBuilder();
        for(int i=0;i<inf.length();i++){
            char c = inf.charAt(i);
            boolean isUnaryMinus = c == '-' && (i == 0 || inf.charAt(i - 1) == '(' || isOperator(inf.charAt(i - 1)));
            
            if (Character.isDigit(c) || isUnaryMinus || c == '.') {
                buff.append(c);
            }
            else if (Character.isLetter(c)) {
                // StringBuilder func = new StringBuilder();
                // func.append(c);
                buff.append(c);
                while (i + 1 < inf.length() && Character.isLetter(inf.charAt(i + 1))) {
                    buff.append(inf.charAt(++i));
                }
            }
            else{
                if(buff.length() > 0){
                    tokens.add(buff.toString());
                    buff.setLength(0);
                }
                if(isOperator(c) || c == '(' || c == ')'){
                    tokens.add(Character.toString(c));
                }
                else if (Character.isWhitespace(c)) {
                    continue;
                }
                
                
                else {
                    throw new IllegalArgumentException("Invalid character: " + c);
                }
            }
        }
        if (buff.length() > 0) {
            tokens.add(buff.toString());
        }
    }
    
    public boolean isOperand(String t) {
        return t.matches("-?[0-9]+(\\.[0-9]+)?");
    }
    public boolean isOperator(char c) {
        return c == '!' || c == '+' || c == '-' || c == '*' || c == '/' 
        || c == '^' || c == '>' || c == '<' || c =='=' || c=='&' || c=='|' || c=='%';
    }
    public boolean isOperator(String t) {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/") || t.equals("^")
        || t.equals("!") || t.equals(">") || t.equals("<") || t.equals("=") || t.equals("&") || t.equals("|") || t.equals("%");
    }
    public boolean isFunction(String t) {
        return t.equals("sin") || t.equals("cos") || t.equals("tan");
    }
    public int precedence(String op) {
        return switch (op) {
            case "!", "sin", "cos", "tan" -> 6;
            case "^" -> 5;
            case "*", "/", "%" -> 4;
            case "+", "-" -> 3;
            case ">", "<", "=" -> 2;
            case "&" -> 1;
            case "|" -> 0;
            default -> -1;
        };
    }
    private boolean right(String op) {
        return op.equals("^") || op.equals("!") || op.equals("sin") || op.equals("cos") || op.equals("tan");
    }
    public void toPost(){
        for(String tok: tokens){
            if(isOperand(tok)){
                q.enqueue(tok);
            }
            else if(tok.equals("(")){
                st.push(tok);
            }
            else if(tok.equals(")")){
                while(!st.isEmpty() && !st.peek().equals("(")){
                    String p = st.pop();
                    q.enqueue(p);
                }
                st.pop();
            }
            else{
                int pre1 = precedence(tok);
                while(!st.isEmpty() && (isOperator(st.peek()) || isFunction(st.peek()))){
                    String top = st.peek();
                    if (pre1 < precedence(top) || (pre1 == precedence(top) && !right(tok))) {
                        q.enqueue(st.pop());
                    }
                    else break;
                }
                st.push(tok);
            }
        }
        while(!st.isEmpty()){
            q.enqueue(st.pop());
        }
        while(!q.isEmpty()){
            post.add(q.dequeue());
        }
    }
    public double parse(String token) {
        token = token.trim();
        try {
            return Double.parseDouble(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid operand: " + token);
        }
    }
    public double apply(String op, double a, double b) {
        switch (op) {
            case "+" -> {
                return a + b;
            }
            case "-" -> {
                return a - b;
            }
            case "*" -> {
                return a * b;
            }
            case "/" -> {
                if (b == 0) {
                    throw new ArithmeticException("Division by 0 is not allowed");
                }
                return a / b;
            }
            case "%" -> {
                return a % b;
            }
            case "^" -> {
                return Math.pow(a, b);
            }
            case ">" -> {
                return (a > b) ? 1 : 0;
            }
            case "<" -> {
                return (a < b) ? 1 : 0;
            }
            case "=" -> {
                return (a == b) ? 1 : 0;
            }
            case "&" -> {
                return (a!=0 && b!=0) ? 1 : 0;
            }
            case "|" -> {
                return (a!=0 || b!=0) ? 1 : 0;
            }
            default -> throw new IllegalArgumentException("Unknown operator: " + op);
        }
    }
    public double applyUnary(String op, double a) {
        switch (op) {
            case "!":
                return a!=0 ? 0 : 1;
            case "sin":
                return Math.sin(a);
            case "cos":
                return Math.cos(a);
            case "tan":
                return Math.tan(a);
            case "-sin":
                return -Math.sin(a);
            case "-cos":
                return -Math.cos(a);
            case "-tan":
                return -Math.tan(a);
            default:
                throw new IllegalArgumentException("Unknown unary operator: " + op);
        }
    }
    public double calculate(){
        URStack<Double> stk = new URStack<>();
        for(String tok:post){
            if(isOperand(tok)){
                stk.push(parse(tok));
            }
            else if (tok.equals("sin") || tok.equals("cos") || tok.equals("tan") || tok.equals("-sin") || tok.equals("-cos") || tok.equals("-tan")) {
                double a = stk.pop();
                stk.push((Double)applyUnary(tok, a));
            }
            else if(!tok.equals("!")){
                double a2 = stk.pop();
                double a1 = stk.pop();
                stk.push((Double)apply(tok,a1,a2));
            }
            else{
                double a1 = stk.pop();
                stk.push((Double)applyUnary(tok, a1));
            }
        }
        if(!stk.isEmpty())return stk.pop();
        return 0.0;
    }
    public void clear(){
        tokens.clear();
        post.clear();
    }
    public static void main(String[] args) {
        String inputFile = args[0];
        String outputFile = args[1];

        try (
            Scanner sc = new Scanner(new File(inputFile));
            PrintWriter out = new PrintWriter(new FileWriter(outputFile))
        ) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                URCalculator cal = new URCalculator();
                cal.split(line);
                cal.toPost();
                // for(String s:cal.post){
                //     System.out.print(s+ "   ");
                // }
                out.printf("%.2f\n", cal.calculate());
                // cal.toPost();
                // for(String s: cal.tokens){
                //     System.out.print(s + " ");
                // }
                // System.out.println();
            }
        } catch (IOException e) {
            System.err.println("File error: " + e.getMessage());
        }
    }
}