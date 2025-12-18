

import java.util.ConcurrentModificationException;
import java.util.Iterator;


public class ArrayDeque<T> implements Iterable<T>{
	int size;
	int front;
	int rear;
	T[] Arr;
	int capacity;
	
	
	public ArrayDeque() {
		Arr=(T[]) new Object[10];
		rear=0;
		front=0;
		capacity=Arr.length;
	}
	
	public ArrayDeque(int size) {
		Arr=(T[]) new Object[size];
		rear=0;
		front=0;
		capacity=Arr.length;
	}
	public ArrayDeque(ArrayDeque<T> arr) {
		front=0;
		rear=0;
		Arr=(T[]) new Object[arr.size];
		for (int i = 0; i < arr.size; i++) {
			this.add(arr.Arr[i]);
		}
		capacity=Arr.length;
	}
	
	public void resize() {
        
        T[] newArr = (T[]) new Object[Arr.length * 2];

        for (int i = 0; i < size; i++) {
            newArr[i] = Arr[(front + i) % Arr.length];
        }

        Arr = newArr;
        front = 0;
        rear = size;
        capacity=Arr.length;
	}
	
	public boolean add(T value) {
		if (size==Arr.length) {
			resize();
		}
		size++;
		Arr[rear]=value;
		rear=(rear+1)%Arr.length;
		return true;
	}
	
	public boolean addAll(ArrayDeque<T> arr) {
		for (int i = 0; i < arr.size; i++) {
			this.add(arr.Arr[i]);
		}
		return true;
	}
	
	public void addLast(T value) {
		add(value);
	}
	
	
	public void addFirst(T value) {
		if (size==Arr.length) {
			resize();
		}
		front= (front-1+Arr.length)%Arr.length;
		Arr[front]=value;
		size++;
	}
	
	public T removeFirst() {
		if (isEmpty()) {
			return null;
		}
		size--;
		T value=Arr[front];
		front= (front+1+Arr.length)%Arr.length;
		return value;
	}
	
	public T removeLast() {
		 if (isEmpty()) {
		        return null;
		    }

		    rear = (rear - 1 + Arr.length) % Arr.length;
		    T value = Arr[rear];
		    Arr[rear] = null;
		    size--;

		    return value;
	}
	
	public T remove() {
		return removeFirst();
	}
	
	public boolean remove(Object o) {
		if (isEmpty()) return false;
		
        T[] newArr = (T[]) new Object[Arr.length * 2];
        
        int index=0;
        boolean value=true;
        for (int i = 0; i < size; i++) {
        	if(Arr[(front + i) % Arr.length]==o) {
        		if (value) {
            		value=false;
            		Arr[(front + i) % Arr.length]=null;
            		continue;
				}
        	}
            newArr[index++] = Arr[(front + i) % Arr.length];
        }
        if (value) {
			return false;
		}
        Arr = newArr;
        front = 0;
        size=(size-1);
        rear = size;	
        return true;
     }
	
	public boolean offer(T value) {
		addLast(value);
		return true;
	}
	
	public boolean offerLast(T value) {
		addLast(value);
		return true;
	}
	
	public boolean offerFirst(T value) {
		addFirst(value);
		return true;
	}
	
	public void clear() {
		front = 0;
		rear = 0;
		size=0;
		Arr =(T[]) new Object[10]; 
	}
	
	public T element() {
		if (isEmpty()) {
			return null;
		}
		return Arr[front];
	}
	
	public T getFirst() {
		return element();	
	}
	
	public T getLast() {
		if (isEmpty()) {
			return null;
		}
		return Arr[(rear - 1 + Arr.length) % Arr.length];
	}
	
	public boolean isEmpty() {
		if (size==0) {
			return true;
		} else {
			return false;
		}
	}
	
	
	
	public T peek() {
		return getFirst();
	}
	
	public T peekFirst() {
		return getFirst();
	}
	
	public T peekLast() {
		return getLast();
	}
	
	public T poll() {
		return remove();
	}
	
	public T pollFirst() {
		return removeFirst();
	}
	
	public T pollLast() {
		return removeLast();
	}
	
	public T pop() {
		return removeFirst();
	}
	
	public void push(T value) {
		addLast(value);
	}
	
	public int size() {
		return size;
	}
	
	public Object[] toArray() {
		Object[] obj = new Object[size];
		for (int i = 0; i < size; i++) {
            obj[i] = Arr[(front+i)%Arr.length];
        }
		return obj;
	}
	
	public T[] toArray(T[] a) {
		if (a.length==0) {
			for (int i = 0; i < size; i++) {
				a[i] = Arr[(front+i)%Arr.length];
			}
			return a;
		}else {
			for (int i = 0; i < a.length; i++) {
				a[i] = Arr[(front+i)%Arr.length];
			}
			return a;
		}
		
	}
	
	public ArrayDeque<T> clone(){
		ArrayDeque<T> arr = new ArrayDeque<>(size);
		for (int i = 0; i < size; i++) {
			arr.add(Arr[(front+i)%size]);
        }
        arr.front=0;
        arr.rear=Arr.length-1;
        arr.size=size;
        return arr;
	}
	
	public boolean contains(Object o) {
		for (int i = 0; i < Arr.length; i++) {
			if (Arr[i]==(T)o) {
				return true;
			}
		}
		return false;
	}
	
	
	
	public String toString() {
		String value="Deque : [";
		for (int i = 0; i <size; i++) {
				if (i==0) value+=Arr[(front+i)%Arr.length];
				else value+=","+Arr[(front+i)%Arr.length];
		}
		value+="]";
		return value;
	}

	public Iterator<T> iterator() {
		return new Iterator<T>(){
			int index=front;
			int count=0;
			final int exceptmodcount=size;
			
			void checkForComodification() {
				if (exceptmodcount!=size) {
					throw new ConcurrentModificationException("Deque modification during iterator");
				}
			}
			@Override
			public boolean hasNext() {
				return count<size;
			}

			@Override
			public T next() {
				checkForComodification();
				if (!hasNext()) {
					return null;
				}
				T value=Arr[index];
				index= (index+1)%Arr.length;
				count++;
				return value;
			}
			
		};

	}

	public Iterator<T> descendingIterator(){
		return new Iterator<T>(){
			int index=rear;
			int count=size;
			
			@Override
			public boolean hasNext() {
				return count>0;
			}

			@Override
			public T next() {
				if (!hasNext()) {
					return null;
				}
				T value=Arr[index];
				index= (index-1+Arr.length)%Arr.length;
				count--;
				return value;
			}
			
		};
	}

	
}