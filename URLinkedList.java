// Author identification:
// My favourite sport: soccer
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
public class URLinkedList<E> implements URList<E>{
    private URNode<E> head;
    private URNode<E> tail;
    private int size;

    public URLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }
    @Override
    public boolean add(E e){
        if(head == null){
            head = tail = new URNode(e, null, null);
            size++;
            // tail = new URNode(e, null, null);
            return true;
        }
        URNode<E> nd = new URNode(e, null, null);
        tail.setNext(nd);
        nd.setPrev(tail);
        tail = nd;
        size +=  1;
        return true;
    }
    // Inserts the specified element at the specified position in this list 
    @Override
	public void add(int index, E element){
        URNode<E> cur = head;
        int i = 0;
        if(index >= size){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        while(i < index){
            cur = cur.next();
            i++;
        }
        URNode<E> nd = new URNode(element, null, null);
        URNode<E> pr = cur.prev();
        cur.setPrev(nd);
        pr.setNext(nd);
        nd.setPrev(pr);
        nd.setNext(cur);
        size++;
    }
    // Appends all of the elements in the specified collection to the end of this list,
	// in the order that they are returned by the specified collection's iterator 
    @Override
	public boolean addAll(Collection<? extends E> c){
        if (c == null) {
            throw new NullPointerException("The specified collection is null");
        }
        if (c.isEmpty()) {
            return false;
        }
        for (E element : c) {
            add(element); 
        }
        return true;
    }
    @Override
    // Inserts all of the elements in the specified collection into this list 
	// at the specified position
	public boolean addAll(int index, Collection<? extends E> c){
        if (c == null) {
            throw new NullPointerException("The specified collection is null");
        }
        if (c.isEmpty()) {
            return false;
        }
        if(index >= size){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        for (E element : c) {
            add(index, element); 
            index++;
        }

        return true;
    }
    @Override
    // Removes all of the elements from this list 
	public void clear(){
        head = null;
        tail = null;
        size = 0;
    }
    @Override
    // Returns true if this list contains the specified element.
	public boolean contains(Object o){
        if (o == null) {
            throw new NullPointerException("The object is null");
        }
        if(head == null) return false;
        URNode<E> cur = head;
        while(cur != null){
            if(cur.element() == o) return true;
            cur = cur.next();
        }
        return false;
    }
    @Override
    // Returns true if this list contains all of the elements of the specified collection
	public boolean containsAll(Collection<?> c){
        if (c == null) {
            throw new NullPointerException("The specified collection is null");
        }
        if (c.isEmpty()) {
            return false;
        }
        for (Object element : c) {
            if(!contains(element)) return false;
        }
        return true;
    }
    @Override
    // Compares the specified object with this list for equality. 
	// Returns true if both contain the same elements. Ignore capacity
	public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null) {
            throw new NullPointerException("The object is null");
        }
        if(!(o instanceof URLinkedList<?>)) return false;
        URLinkedList<?> other = (URLinkedList<?>) o;
        if(size != other.size) return false;
        URNode<E> curr1 = head;
        URNode<?> curr2 = other.head;

        while(curr1 != null && curr2 != null) {
            if(curr1.element() != curr2.element()){
                return false; 
            }
            curr1 = curr1.next();
            curr2 = curr2.next();
        }
        return true; 
    }
   @Override
    // Returns the element at the specified position in this list.
	public E get(int index){
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        int i = 0;
        URNode<E> cur = head;
        while(i < index){
            cur = cur.next();
            i++;
        }
        return cur.element();
    }
   @Override
    // Returns the index of the first occurrence of the specified element in this list, 
	// or -1 if this list does not contain the element.
	public int indexOf(Object o){
        if(head == null) return -1;
        if (o == null) {
            throw new NullPointerException("The object is null");
        }
        URNode<E> cur = head;
        int i=0;
        while(cur != null && i < size){
            if(cur.element() == o) return i;
            cur = cur.next();
            i++;
        }
        return -1;
    }
    @Override
    // Returns true if this list contains no elements.
	public boolean isEmpty(){
        return (head == null);
    }
    @Override
    // Returns an iterator over the elements in this list in proper sequence.
	public Iterator<E> iterator() {
        return new Iterator<E>() {
            private URNode<E> cur = head;
            @Override
            public boolean hasNext() {
                return cur != null;
            }
            @Override
            public E next() {
                if(cur == null){
                    throw new NoSuchElementException();
                }
                E element = cur.element();
                cur = cur.next();
                return element;
            }
            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }


    @Override
    // Removes the element at the specified position in this list 
	public E remove(int index){
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        int i = 0;
        URNode<E> cur = head;
        while(i < index){
            cur = cur.next();
            i++;
        }
        E ele = cur.element();
        URNode<E> pre = cur.prev();
        URNode<E> nxt = cur.next();
        if (pre == null) {  // removing head
            head = nxt;
            if (nxt != null) {
                nxt.setPrev(null);
            }
        } else if (nxt == null) {  // removing tail
            tail = pre;
            pre.setNext(null);
        } else {  // removing in the middle
            pre.setNext(nxt);
            nxt.setPrev(pre);
        }

        size--;
        return ele;
    }

    @Override
    // Removes the first occurrence of the specified element from this list,
	// if it is present 
	public boolean remove(Object o){
        if (o == null) {
            throw new NullPointerException("The object is null");
        }
        if(!contains(o)) return false;
        int ind = indexOf(o);
        remove(ind);
        return true;
    }
    @Override
    // Removes from this list all of its elements that are contained
	//  in the specified collection
	public boolean removeAll(Collection<?> c){
        if (c == null) {
            throw new NullPointerException("The collection is null");
        }
        if(!containsAll(c)) return false;
        for(Object o: c){
            remove(o);
        }
        return true;
    }
    @Override
    // Replaces the element at the specified position in this list
	// with the specified element 
	public E set(int index, E element){
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (element == null) {
            throw new NullPointerException("The element is null");
        }
        int i = 0;
        URNode<E> cur = head;
        while(i < index){
            cur = cur.next();
            i++;
        }
        cur.setElement(element);
        return cur.element();
    }
    @Override
    // Returns the number of elements in this list.
	public int size(){
        return size;
    }
    @Override
    // Returns a view of the portion of this list 
	// between the specified fromIndex, inclusive, and toIndex, exclusive.
    public URList<E> subList(int fromIndex, int toIndex){
        if (fromIndex < 0 || fromIndex > size) {
            throw new IndexOutOfBoundsException("Index: " + fromIndex + ", Size: " + size);
        }
        if (toIndex < 0 || toIndex > size) {
            throw new IndexOutOfBoundsException("Index: " + toIndex + ", Size: " + size);
        }
        if(fromIndex > toIndex){
            throw new IllegalArgumentException("fromIndex(" + fromIndex + ") > toIndex(" + toIndex + ")");
        }
        URList<E> ans = new URLinkedList<>();
        int l = fromIndex;
        int r = toIndex;
        int i = 0;
        URNode<E> cur = head;
        while(i < l){
            cur = cur.next();
            i++;
        }
        while(i <= r){
            ans.add(cur.element());
            cur = cur.next();
            i++;
        }
        return ans;
    }
    @Override
    // Returns an array containing all of the elements in this list
	//  in proper sequence (from first to the last element).
    public Object[] toArray(){
        if(head == null){
            throw new NullPointerException("Hello");
        }
        Object[] ans = new Object[size];
        int i=0;
        URNode<E> cur = head;
        while(i < size){
            ans[i] = cur.element();
            i++;
            cur = cur.next();
        }
        return ans;
    }

    // Inserts the specified element at the beginning of this list.
    public void addFirst(E e){
        URNode<E> cur = new URNode<>(e, null, null);
        if(head == null){
            head = cur;
            tail = cur;
            size++;
            return;
        }
        URNode<E> h = head;
        h.setPrev(cur);
        cur.setNext(h);
        head = cur;
        size++;
    }
    // Appends the specified element to the end of this list.
    public void addLast(E e){
        URNode<E> cur = new URNode<>(e, null, null);
        if(head == null){
            head = cur;
            tail = cur;
            size++;
            return;
        }
        URNode<E> t = tail;
        t.setNext(cur);
        cur.setPrev(t);
        tail = cur;
        size++;
    }
    // Retrieves, but does not remove, the first element of this list, or returns null if
    // this list is empty.
    public E peekFirst(){
        if(head == null){
            return null;
        }
        return head.element();
    }
    // Retrieves, but does not remove, the last element of this list, or returns null if
    // this list is empty.
    public E peekLast(){
        if(head == null){
            return null;
        }
        return tail.element();
    }
    // Retrieves and removes the first element of this list, or returns null if this list
    // is empty.
    public E pollFirst(){
        if(head == null){
            return null;
        } 
        E ele = head.element();
        head = head.next();
        if (head != null) {
            head.setPrev(null);
        } else {
            tail = null; // list became empty
        }
        size--;
        return ele;
    }
    // Retrieves and removes the last element of this list, or returns null if this list
    // is empty.
    public E pollLast(){
        if(head == null){
            return null;
        }
        return remove(size-1);
    }
}