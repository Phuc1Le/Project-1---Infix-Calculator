// Author identification:
// My favourite sport: soccer
import java.util.NoSuchElementException;
public class URQueue<T>{
    private URLinkedList<T> q;
    public URQueue(){
        q = new URLinkedList<>();
    } 
    public void enqueue(T ele){
        q.add(ele);
    }
    public T dequeue(){
        if(q.isEmpty()){
            throw new NoSuchElementException();
        }
        return q.pollFirst();
    }
    public T front(){
        if(q.isEmpty()){
            throw new NoSuchElementException();
        }
        return q.peekFirst();
    }
    public boolean isEmpty(){
        return q.isEmpty();
    }
}