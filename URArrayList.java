// Author identification:
// My favourite sport: soccer
import java.util.Collection;
import java.util.Iterator;
public class URArrayList<E> implements URList<E>{
    private int allo;
    private int size;
    private E[] arr;
    public URArrayList() {
        allo = 16;
        size = 0;
        arr = (E[]) new Object[allo];
    }
    public URArrayList(int al){
        allo = al;
        size=0;
        arr = (E[]) new Object[allo];
    }
    public void resize(int s){
        E[] n = (E[]) new Object[s];
        for(int i=0;i<size;i++){
            n[i] = arr[i];
        }
        allo = s;
        arr = n;
    }
    @Override
    public boolean add(E e){
        if(allo == size){
            resize(size*2);
        }
        arr[size] = e;
        size++;
        return true;
    }
    // Inserts the specified element at the specified position in this list 
    @Override
	public void add(int index, E element){
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (allo == size) {
            resize(size * 2);
        }
        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        arr[index] = element;
        size += 1;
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
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (c == null) {
            throw new NullPointerException("The specified collection is null");
        }
        if (c.isEmpty()) {
            return false;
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
        for (int i = 0; i < size; i++) {
            arr[i] = null;
        }
        size = 0;
    }
    @Override
    // Returns true if this list contains the specified element.
	public boolean contains(Object o){

        for (int i = 0; i < size; i++) {
            if (arr[i] == null) {
                if (o == null) return true; 
            } 
            else if (arr[i] == o) {
                return true;
            }
        }
        return false;
    }
    @Override
    // Returns true if this list contains all of the elements of the specified collection
	public boolean containsAll(Collection<?> c){
        if (c == null) {
            throw new NullPointerException("The collection is null");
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
        if (o == null) {
            throw new NullPointerException("The object is null");
        }
        if (!(o instanceof URList)) return false;
        URList<?> other = (URList<?>) o;
        if (size != other.size()) return false;
        for(int i=0;i<size;i++){
            if(arr[i].equals(other.get(i))){
                return false;
            }
        }
        return true; 
    }
   @Override
    // Returns the element at the specified position in this list.
	public E get(int index){
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return arr[index];
    }
   @Override
    // Returns the index of the first occurrence of the specified element in this list, 
	// or -1 if this list does not contain the element.
	public int indexOf(Object o){
        if (o == null) {
            throw new NullPointerException("The object is null");
        }
        for (int i = 0; i < size; i++) {
            if (arr[i] == o) {
                return i;
            }
        }
        return -1;
    }
    @Override
    // Returns true if this list contains no elements.
	public boolean isEmpty(){
        return (size == 0);
    }
    @Override
    // Returns an iterator over the elements in this list in proper sequence.
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int cur = 0;

            @Override
            public boolean hasNext() {
                return cur < size;
            }

            @SuppressWarnings("unchecked")
            @Override
            public E next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                return (E) arr[cur++];
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException("remove not supported");
            }
        };
    }



    @Override
    // Removes the element at the specified position in this list 
	public E remove(int index){
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        E ans = arr[index];
        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[size-1] = null;
        size--;
        
        return ans;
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
    public boolean removeEvery(Object o){
        if (o == null) {
            throw new NullPointerException("The object is null");
        }
        if(!contains(o)) return false;
        while(contains(o)){
            int ind = indexOf(o);
            remove(ind);
        }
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
            removeEvery(o);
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
        arr[index] = element;
        return element;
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
        URList<E> ans = new URArrayList<>(toIndex - fromIndex + 1);
        for(int i=fromIndex;i<toIndex;i++){
            E ele = arr[i];
            ans.add(ele);
        }
        return ans;
    }
    @Override
    // Returns an array containing all of the elements in this list
	//  in proper sequence (from first to the last element).
    public Object[] toArray(){
        Object[] ans = new Object[size];
        for(int i=0;i<size;i++){
            ans[i] = arr[i];
        }
        return ans;
    }

    // Increases the capacity of this ArrayList instance, if necessary,
    // to ensure that it can hold at least the number of elements specified
    // by the minimum capacity argument.
    public void ensureCapacity(int minCapacity){
        if (minCapacity < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + minCapacity);
        }
        if (minCapacity <= allo) {
            return; // no need to resize
        }
        resize(minCapacity);
    }
    // Returns the current capacity of the list
    public int getCapacity(){
        return allo;
    }
}