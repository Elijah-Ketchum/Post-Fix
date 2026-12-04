package classes;

public class SinglyLinkedList<E> {
	
	/*-------- nexted Node class --------*/
	private static class Node<E> {
		private E element;
		private Node<E> next;
		public Node(E e, Node<E> n) {
			element = e;
			next = n;
		}
		public E getElement() {return element;}
		public Node<E> getNext() {return next;}
		public void setNext(Node<E> n) {next = n;}
		
	}/*-------- end of nested Node class --------*/
	
	// instance variables of the SinglyLinkedList
	private Node<E> head = null;
	private Node<E> tail = null;
	private int size = 0;
	public SinglyLinkedList() {}
	
	public int size() {return size;}
	public boolean isEmpty() {return size == 0;}
	
	//removes fist element
	public E first() {
		if (isEmpty()) {return null;}
		return head.getElement();
	}
	
	// returns last element
	public E last() {
		if (isEmpty()) {return null;}
		return tail.getElement();
	}
	
	// adds element e to front of list
	public void addFirst(E e) {
		head = new Node<>(e, head);
		if (size == 0) {tail = head;}
		size++;
	}
	
	// adds element e to end of list
	public void addLast(E e) {
		Node<E> newest = new Node<>(e, null);
		if (isEmpty()) {head = newest;}
		else {tail.setNext(newest);}
		tail = newest;
		size++;
	}
	
	// removes and returns the first element
	public E removeFirst() {
		if (isEmpty()) {return null;}
		E answer = head.getElement();
		head = head.getNext();
		size--;
		if (size == 0) {tail = null;}
		return answer;
	}
}
