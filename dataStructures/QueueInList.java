package dataStructures;

import dataStructures.exceptions.EmptyQueueException;
/**
 * Spatial complexity: O(n) where n is the number of elements
 * 
 * @param <E> Generic element
 */
public class QueueInList<E> implements Queue<E> {

	private static final long serialVersionUID = 1L;
	// Memory of the queue: a list.
	private final List<E> list;

	/**
	 * Constructor.
	 * 
	 * Temporal complexity O(1)
	 */
	public QueueInList() {
		list = new SinglyLinkedList<>();
	}

	/**
	 * Checks if the queue is empty
	 * 
	 * @return true if the queue is empty, otherwise false
	 */
	@Override
	public boolean isEmpty() {
		return list.isEmpty();
	}

	/**
	 * Returns the size of the queue
	 * 
	 * @return size of the queue
	 */
	@Override
	public int size() {
		return list.size();
	}

	/**
	 * Appends the given element to the end of the queue.
	 * 
	 * @param element to be added to the queue
	 */
	@Override
	public void enqueue(E element) {
		list.addLast(element);
	}

	/**
	 * Returns the element at the front of the queue
	 * 
	 * @return E element at the front of the queue
	 * @throws EmptyQueueException if the queue is empty
	 */
	@Override
	public E peek() {
		if (this.isEmpty()) {
			throw new EmptyQueueException();
		}
		return list.getFirst();
	}

	/**
	 * Dequeues (removes) the element at the front of the queue and returns it.
	 * 
	 * @return E element that was at the front of the queue and was removed
	 * @throws EmptyQueueException if the queue is empty
	 */
	@Override
	public E dequeue() {
		if (this.isEmpty()) {
			throw new EmptyQueueException();
		}
		E elem = list.getFirst();
		list.removeFirst();
		return elem;
	}

}
