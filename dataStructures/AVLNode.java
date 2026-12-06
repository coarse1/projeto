package dataStructures;

/**
 * AVL Tree Node
 * 
 * @author AED Team
 * @version 1.0
 * @param <E> Generic Element
 */
class AVLNode<E> extends BTNode<E> {
	private static final long serialVersionUID = 1L;
	// Height of the node
	int height;

	public AVLNode(E elem) {
		super(elem);
		height = 0;
	}

	public int height() {
		return height;
	}

	public void recalculateHeight() {
		AVLNode<E> left = ((AVLNode<E>) getLeftChild());
		AVLNode<E> right = ((AVLNode<E>) getRightChild());
		int leftH = (left == null ? -1 : left.height());
		int rightH = (right == null ? -1 : right.height());
		height = 1 + Math.max(leftH, rightH);
	}

}
