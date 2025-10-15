Name: Le Hong Phuc (Phillip)
Email: ple6@u.rochester.edu
Mobile Phone: 585 305 5825

Source code includes:
- URCalculator.java
- URArrayList.java
- URLinkedList.java
- URList.java
- URNode.java
- URQueue.java
- URStack.java
- infix_expr_short.txt
- results.txt
- postfix_eval_short.txt
- README.md
- OUTPUT

How my code works:
- I use my URStack and URQueue to do the Shunting Yard algorithm. First I split the input to String type tokens. Next, I transform the infix ArrayList to the postfix. Then, the function calculate() reads the postfix evaluations and returns the results in Double type.

To run the code:
    javac URCalculator.java
    java URCalculator infix_expr_short.txt results.txt
The output is written to the results.txt file

I have compared the results.txt with postfix_eval_short.txt and there was no difference

I added extra testcases for extra credit (sin, cos, tan, %, unary minus) starting from line 26 in the infix_expr_short.txt file. I also handled division by 0 by throwing an error. My program doesn't require space between tokens for the input => expected extra credit: 23%.

One obstacle I encountered was debugging the ArrayList and LinkedList class for the Stack and Queue. I realized some bugs in those classes, which I submitted for Lab 4, and fixed them all for the implementation of URStack and URQueue.