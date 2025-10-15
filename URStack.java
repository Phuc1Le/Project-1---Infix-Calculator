// Author identification:
// My favourite sport: soccer
import java.util.EmptyStackException;
public class URStack<T>{
    private URLinkedList<T> st;
    public URStack(){
        st = new URLinkedList<>();
    } 
    public void push(T ele){
        st.addFirst(ele);
    }
    public T pop(){
        if(st.isEmpty()){
            throw new EmptyStackException();
        }
        return st.pollFirst();
    }
    public T peek(){
        if(st.isEmpty()){
            throw new EmptyStackException();
        }
        return st.peekFirst();
    }
    public boolean isEmpty(){
        return st.isEmpty();
    }
    public int size(){
        return st.size();
    }
}