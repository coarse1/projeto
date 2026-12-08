package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * Breadth First Search Binary Tree iterator
 * 
 * Spatial complexity: O(n) where n is the number of elements in the tree
 * 
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */

class BreadthIterator<E> implements Iterator<E> {

	private final BTNode<E> root;
	private Queue<BTNode<E>> queue;

	/**
	 * Constructor
	 * 
	 * Temporal complexity: O(1)
	 * 
	 * @param root of the tree
	 */
	BreadthIterator(BTNode<E> root){
		this.root = root;
		rewind();
	}

	/**
	 * Checks if there is a next element
	 * 
	 * Temporal complexity: O(1)
	 * 
	 * @return true if there is a next element, false if not
	 */
	@Override
	public boolean hasNext() {
		return !queue.isEmpty();
	}

	/**
	 * Returns the next element of the iteration.
	 * Throws an exception if there is no next element
	 * 
	 * Temporal Complexity: O(1)
	 * 
	 * @return the next E element in the iteration
	 * @throws NoSuchElementException if there is no next element 
	 */
	@Override
	public E next() throws NoSuchElementException {
		if(!hasNext())
			throw new NoSuchElementException();
		BTNode<E> node = queue.dequeue();
		if(node.getLeftChild() != null)
			queue.enqueue((BTNode<E>) node.getLeftChild());
		if(node.getRightChild() != null)
			queue.enqueue((BTNode<E>) node.getRightChild());
		return node.getElement();
	}

	/**
	 * Rewinds to the start of the iteration
	 * 
	 * Temporal complexity: O(1) - addLast is O(1) for a linked list
	 * 
	 */
	@Override
	public void rewind() {
		queue = new QueueInList<>();
		if(root != null)
			queue.enqueue(root);
	}
}
