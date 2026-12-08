package dataStructures;

/**
 * AVL Tree Node
 * 
 * Spatial complexity O(1)
 * 
 * @author AED Team
 * @version 1.0
 * @param <E> Generic Element
 */
class AVLNode<E> extends BTNode<E> {
	private static final long serialVersionUID = 1L;
	// Height of the node
	int height;

	/**
	 * Constructor.
	 * 
	 * Temporal complexity O(1)
	 * 
	 * @param elem - element stored in the node
	 */
	public AVLNode(E elem) {
		super(elem);
		height = 0;
	}

	/**
	 * Returns the height of the node.
	 * 
	 * Temporal complexity O(1)
	 * 
	 * @return height of the node
	 */
	public int height() {
		return height;
	}

	/**
	 * Calculates the height of this node, using the height of its left and right children.
	 * 
	 * Temporal complexity O(1)
	 * 
	 */
	public void recalculateHeight() {
		AVLNode<E> left = ((AVLNode<E>) getLeftChild());
		AVLNode<E> right = ((AVLNode<E>) getRightChild());
		int leftH = (left == null ? -1 : left.height());
		int rightH = (right == null ? -1 : right.height());
		height = 1 + Math.max(leftH, rightH);
	}

}
