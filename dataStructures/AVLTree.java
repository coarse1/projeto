package dataStructures;

/**
 * AVL Tree Sorted Map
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
	 */
	public AVLTree() {
		super();
	}

	public AVLTree(Comparator<K> compare) {
		super(compare);
	}

	/**
	 * If exists an entry with this Key, update the node with new element and return
	 * the old value of the entry otherwise, insert the newNode, "rebalance" from
	 * the insertion position and return value
	 *
	 * @param key
	 * @param value
	 * @return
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
	 * If does not exist a entry with this Key, return null otherwise, remove the
	 * node where is the element with this key, "rebalance" from the removal
	 * position and return value
	 * 
	 * @param key whose entry is to be removed from the map
	 * @return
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
	 * completed with O(log n)running time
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

	@SuppressWarnings("unused")
	private void invariant() {
		assert isAVL() : "AVL tree";
	}

	private boolean isAVL() {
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