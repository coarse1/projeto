package dataStructures;

/**
 * Advanced Binary Search Tree
 * 
 * Spatial complexity O(n) where n is the number of elements
 * 
 * @author AED Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
abstract class AdvancedBSTree<K extends Comparable<K>, V> extends BSTree<K, V> {
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor
	 * 
	 * Time complexity O(1)
	 */
	public AdvancedBSTree() {
		super();
	}

	/**
	 * Constructor with comparator
	 * 
	 * Time complexity O(1)
	 * 
	 * @param compare - comparator to compare keys
	 */
	public AdvancedBSTree(Comparator<K> compare) {
		super(compare);
	}

	/**
	 * Performs a single left rotation rooted at z node. Node y was a right child of
	 * z before the rotation, then z becomes the left child of y after the rotation.
	 * z=a / \ t1 y=b / \ t2 x=c / \ t3 t4
	 * 
	 * Time complexity O(1)
	 * 
	 * @param z - root of the rotation
	 * @pre: z has a right child
	 */
	void rotateLeft(BTNode<Entry<K, V>> z) {
		BTNode<Entry<K, V>> grandparent = (BTNode<Entry<K, V>>) z.getParent();
		BTNode<Entry<K, V>> child = (BTNode<Entry<K, V>>) z.getRightChild();
		BTNode<Entry<K, V>> grandchild = (BTNode<Entry<K, V>>) child.getLeftChild();

		z.setParent(child);
		z.setRightChild(grandchild);
		child.setParent(grandparent);
		child.setLeftChild(z);

		if (grandchild != null)
			grandchild.setParent(z);

		if (grandparent == null)
			root = child;
		else if (z == grandparent.getLeftChild())
			grandparent.setLeftChild(child);
		else
			grandparent.setRightChild(child);
	}

	/**
	 * Performs a single right rotation rooted at z node. Node y was a left child of
	 * z before the rotation, then z becomes the right child of y after the
	 * rotation. * z=c / \ y=b t4 / \ x=a t3 / \ t1 t2
	 * 
	 * Time complexity O(1)
	 * 
	 * @param z - root of the rotation
	 * @pre: z has a left child
	 */
	void rotateRight(BTNode<Entry<K, V>> z) {
		BTNode<Entry<K, V>> grandparent = (BTNode<Entry<K, V>>) z.getParent();
		BTNode<Entry<K, V>> child = (BTNode<Entry<K, V>>) z.getLeftChild();
		BTNode<Entry<K, V>> grandchild = (BTNode<Entry<K, V>>) child.getRightChild();

		z.setParent(child);
		z.setLeftChild(grandchild);
		child.setParent(grandparent);
		child.setRightChild(z);

		if (grandchild != null)
			grandchild.setParent(z);

		if (grandparent == null)
			root = child;
		else if (z == grandparent.getLeftChild())
			grandparent.setLeftChild(child);
		else
			grandparent.setRightChild(child);
	}

	/**
	 * Performs a tri-node restructuring (a single or double rotation). Assumes the
	 * nodes are in one of following configurations:
	 * 
	 * <pre>
	 *          z=c       z=c        z=a         z=a
	 *          /  \      /  \       /  \        /  \
	 *        y=b  t4   y=a  t4    t1  y=c     t1  y=b
	 *       /  \      /  \           /  \         /  \
	 *     x=a  t3    t1 x=b        x=b  t4       t2 x=c
	 *    /  \          /  \       /  \             /  \
	 *   t1  t2        t2  t3     t2  t3           t3  t4
	 * </pre>
	 * 
	 * Time complexity O(1)
	 * 
	 * @param x - grandchild node to use for the restructuring
	 * @return the new root of the restructured subtree
	 */
	BTNode<Entry<K, V>> restructure(BTNode<Entry<K, V>> x) {
		BTNode<Entry<K, V>> parent = (BTNode<Entry<K, V>>) x.getParent();
		BTNode<Entry<K, V>> grandparent = (BTNode<Entry<K, V>>) parent.getParent();

		boolean leftLeft = parent == grandparent.getLeftChild() && x == parent.getLeftChild();
		boolean rightRight = parent == grandparent.getRightChild() && x == parent.getRightChild();
		boolean leftRight = parent == grandparent.getLeftChild() && x == parent.getRightChild();
		boolean rightLeft = parent == grandparent.getRightChild() && x == parent.getLeftChild();

		if (leftLeft)
			rotateRight(grandparent);
		if (rightRight)
			rotateLeft(grandparent);

		if (leftLeft || rightRight)
			return parent;

		if (leftRight) {
			rotateLeft(parent);
			rotateRight(grandparent);
		}
		if (rightLeft) {
			rotateRight(parent);
			rotateLeft(grandparent);
		}

		return x;
	}

}
