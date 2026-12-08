package dataStructures;

/**
 * AVL Tree Sorted Map
 * 
 * Spatial complexity O(n) where n is the number of elements
 * 
 * @author AED Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class AVLTree<K extends Comparable<K>, V> extends AdvancedBSTree<K, V> {
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor
	 * 
	 * Temporal complexity O(1)
	 * 
	 */
	public AVLTree() {
		super();
	}

	/**
	 * Constructor with comparator
	 * 
	 * Temporal complexity O(1)
	 * 
	 * @param compare - comparator to compare keys
	 */
	public AVLTree(Comparator<K> compare) {
		super(compare);
	}

	/**
	 * If there is an entry in the tree whose key is the specified key,
	 * replaces its value by the specified value and returns the old value;
	 * otherwise, inserts the entry (key, value) and returns null.
	 * 
	 * If a new entry is inserted into the tree, rebalances the tree as necessary.
	 * 
	 * Temporal complexity: 
	 * 
	 * best case O(1)
	 * average case O(log n)
	 * worst case O(log n)
	 *
	 * @param key - a given key
	 * @param value - a given value
	 * @return old value V that was originally in the node, or null if there was no entry with the given key
	 */
	public V put(K key, V value) {
		Entry<K, V> element = new Entry<>(key, value);
		if (isEmpty()) {
			root = new AVLNode<>(element);
			currentSize++;
			return null;
		}
		AVLNode<Entry<K, V>> parent = null;
		AVLNode<Entry<K, V>> node = (AVLNode<Entry<K, V>>) root;
		int cmp = 0;
		while (node != null) {
			cmp = comparator.compare(key, node.getElement().key());
			if (cmp == 0) {
				V old = node.getElement().value();
				node.setElement(element);
				return old;
			}
			parent = node;
			node = (AVLNode<Entry<K, V>>) (cmp < 0 ? node.getLeftChild() : node.getRightChild());
		}

		AVLNode<Entry<K, V>> newNode = new AVLNode<>(element);
		newNode.setParent(parent);
		if (cmp < 0)
			parent.setLeftChild(newNode);
		else
			parent.setRightChild(newNode);
		currentSize++;
		rebalance(newNode);
		return null;
	}

	/**
	 * If there is an entry in the tree whose key is the specified key, removes it
	 * from the tree and returns its value; otherwise, returns null.
	 * 
	 * If an entry is removed, rebalances the tree.
	 * 
	 * Temporal complexity:
	 * 
	 * best case O(1)
	 * average case O(log n)
	 * worst case O(log n)
	 * 
	 * @param key whose entry is to be removed from the tree
	 * @return old value V that was in the removed entry, or null if there was no entry with the given key
	 */
	public V remove(K key) {
		AVLNode<Entry<K, V>> node = (AVLNode<Entry<K, V>>) root;
		while (node != null) {
			int cmp = comparator.compare(key, node.getElement().key());
			if (cmp == 0)
				break;
			node = (AVLNode<Entry<K, V>>) (cmp < 0 ? node.getLeftChild() : node.getRightChild());
		}

		if (node == null)
			return null;

		V old = node.getElement().value();
		if (node.getLeftChild() != null && node.getRightChild() != null) {
			AVLNode<Entry<K, V>> min = (AVLNode<Entry<K, V>>) ((AVLNode<Entry<K, V>>) node.getRightChild())
					.furtherLeftElement();
			node.setElement(min.getElement());
			node = min;
		}

		AVLNode<Entry<K, V>> child = (AVLNode<Entry<K, V>>) (node.getLeftChild() != null ? node.getLeftChild()
				: node.getRightChild());
		AVLNode<Entry<K, V>> parent = (AVLNode<Entry<K, V>>) node.getParent();

		if (child != null)
			child.setParent(parent);

		if (parent == null)
			root = child;
		else if (parent.getLeftChild() == node)
			parent.setLeftChild(child);
		else
			parent.setRightChild(child);
		currentSize--;
		rebalance(parent);
		return old;
	}

	/**
	 * Rebalance method called by insert and remove. Traverses the path from zPos to
	 * the root. For each node encountered, we recompute its height and perform a
	 * trinode restructuring "restructure" if it's unbalanced. the rebalance is
	 * completed in O(log n)running time
	 * 
	 * Temporal complexity O(log n)
	 * 
	 * @param zPos - position from where to start the restructuring
	 */
	void rebalance(AVLNode<Entry<K, V>> zPos) {
		AVLNode<Entry<K, V>> node = zPos;
		while (node != null) {
			node.recalculateHeight();
			AVLNode<Entry<K, V>> left = (AVLNode<Entry<K, V>>) node.getLeftChild();
			AVLNode<Entry<K, V>> right = (AVLNode<Entry<K, V>>) node.getRightChild();
			int leftH = (left == null ? -1 : left.height());
			int rightH = (right == null ? -1 : right.height());

			if (Math.abs(leftH - rightH) > 1) {
				AVLNode<Entry<K, V>> y = tallestChild(node);
				AVLNode<Entry<K, V>> x = tallestChild(y);
				node = (AVLNode<Entry<K, V>>) restructure(x);
				left = (AVLNode<Entry<K, V>>) node.getLeftChild();
				right = (AVLNode<Entry<K, V>>) node.getRightChild();
				left.recalculateHeight();
				right.recalculateHeight();
				node.recalculateHeight();
			}
			node = (AVLNode<Entry<K, V>>) node.getParent();
		}
	}

	/**
	 * Returns the child with the greatest height, of the specified node.
	 * 
	 * Temporal complexity: O(1)
	 * 
	 * @param node - parent node whose tallest child is to be returned
	 * @return child node with greatest height
	 */
	private AVLNode<Entry<K, V>> tallestChild(AVLNode<Entry<K, V>> node) {
		AVLNode<Entry<K, V>> left = (AVLNode<Entry<K, V>>) node.getLeftChild();
		AVLNode<Entry<K, V>> right = (AVLNode<Entry<K, V>>) node.getRightChild();
		int leftH = (left == null ? -1 : left.height());
		int rightH = (right == null ? -1 : right.height());

		if (leftH == rightH) {
			return (node == root || node == ((AVLNode<Entry<K, V>>) node.getParent()).getLeftChild() ? left : right);
		}

		return (leftH > rightH ? left : right);
	}

	/**
	 * Asserts that the AVL tree invariants (key ordering, balance factors, and heights) hold.
	 * 
	 * Temporal complexity: O(n)
	 * 
	 */
	@SuppressWarnings("unused")
	private void invariant() {
		assert isAVL() : "AVL tree";
	}

	/**
	 * Checks if the tree is an AVL tree. In other words, if the AVL tree invariants hold.
	 * 
	 * 
	 * Checks if the tree satisfies both the binary search tree ordering property
	 * and the AVL height-balance invariant across all nodes.
	 * 
	 * Temporal complexity: best case O(1), worst and average case O(n), where n is the number of elements.
	 * 
	 * @return true iff the tree is a valid AVL tree
	 */
	protected boolean isAVL() {
		if (isEmpty())
			return true;

		Iterator<Entry<K, V>> it = iterator();
		K prev = it.next().key();
		while (it.hasNext()) {
			K key = it.next().key();
			if (comparator.compare(prev, key) >= 0)
				return false;
			prev = key;
		}

		return isAVL((AVLNode<Entry<K, V>>) root);
	}

	/**
	 * 
	 * Recursively checks that the subtree rooted at the given node satisfies
	 * the AVL height-balance property and has accurate heights.
	 * 
	 * Temporal complexity: best case O(1), worst and average case O(n), where n is the number
	 * of nodes in the subtree rooted at node.
	 * 
	 * @param node - root of the subtree
	 * @return true iff the subtree rooted at node is height-balanced with valid heights
	 */
	private boolean isAVL(AVLNode<Entry<K, V>> node) {
		if (node == null)
			return true;

		AVLNode<Entry<K, V>> left = (AVLNode<Entry<K, V>>) node.getLeftChild();
		AVLNode<Entry<K, V>> right = (AVLNode<Entry<K, V>>) node.getRightChild();

		int leftH = (left == null ? -1 : left.height());
		int rightH = (right == null ? -1 : right.height());

		if (Math.abs(leftH - rightH) > 1)
			return false;

		if (node.height() != 1 + Math.max(leftH, rightH))
			return false;

		return isAVL(left) && isAVL(right);

	}

}