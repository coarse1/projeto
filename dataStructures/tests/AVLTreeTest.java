package dataStructures.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import dataStructures.AVLTree;
import dataStructures.Iterator;
import dataStructures.Map.Entry;
import dataStructures.exceptions.EmptyMapException;
import dataStructures.exceptions.NoSuchElementException;

class AVLTreeTest {
	private static class AVLTreeTestClass<K extends Comparable<K>, V> extends AVLTree<K, V> {

		private static final long serialVersionUID = 1L;

		public boolean isAVL() {
			return super.isAVL();
		}

	}

	@Test
	void putAndGetTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		assertTrue(tree.isEmpty());
		assertEquals(0, tree.size());
		assertNull(tree.get(50));

		assertNull(tree.put(50, "a"));
		assertEquals(1, tree.size());

		assertNull(tree.put(25, "b"));
		assertEquals(2, tree.size());

		assertNull(tree.put(75, "c"));
		assertEquals(3, tree.size());

		assertNull(tree.put(20, "d"));
		assertEquals(4, tree.size());

		assertNull(tree.put(30, "e"));
		assertEquals(5, tree.size());

		assertNull(tree.put(70, "f"));
		assertEquals(6, tree.size());

		assertNull(tree.put(80, "g"));
		assertEquals(7, tree.size());

		assertEquals("a", tree.get(50));
		assertEquals("b", tree.get(25));
		assertEquals("c", tree.get(75));
		assertEquals("d", tree.get(20));
		assertEquals("e", tree.get(30));
		assertEquals("f", tree.get(70));
		assertEquals("g", tree.get(80));

		assertNull(tree.get(90));
		assertNull(tree.get(85));
		assertNull(tree.get(5));
		assertNull(tree.get(27));
		assertNull(tree.get(79));

		assertEquals("a", tree.put(50, "A"));
		assertEquals("f", tree.put(70, "F"));
		assertEquals("d", tree.put(20, "D"));
		assertEquals("b", tree.put(25, "B"));
		assertEquals(7, tree.size());
		assertFalse(tree.isEmpty());

		assertEquals("A", tree.get(50));
		assertEquals("B", tree.get(25));
		assertEquals("c", tree.get(75));
		assertEquals("D", tree.get(20));
		assertEquals("e", tree.get(30));
		assertEquals("F", tree.get(70));
		assertEquals("g", tree.get(80));

		assertTrue(tree.isAVL());
	}

	@Test
	void rightRotationTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		tree.put(30, "a");
		tree.put(20, "b");
		tree.put(15, "c");

		assertEquals(3, tree.size());
		assertTrue(tree.isAVL());

		tree.put(10, "d");
		tree.put(5, "e");
		tree.put(2, "f");

		assertEquals(6, tree.size());
		assertTrue(tree.isAVL());

		Iterator<Entry<Integer, String>> it = tree.iterator();
		Entry<Integer, String> entry = it.next();

		assertEquals(2, entry.key());
		assertEquals("f", entry.value());

		entry = it.next();
		assertEquals(5, entry.key());
		assertEquals("e", entry.value());

		entry = it.next();
		assertEquals(10, entry.key());
		assertEquals("d", entry.value());

		entry = it.next();
		assertEquals(15, entry.key());
		assertEquals("c", entry.value());

		entry = it.next();
		assertEquals(20, entry.key());
		assertEquals("b", entry.value());

		entry = it.next();
		assertEquals(30, entry.key());
		assertEquals("a", entry.value());

		assertFalse(it.hasNext());
	}

	@Test
	void leftRotationTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		tree.put(30, "a");
		tree.put(40, "b");
		tree.put(45, "c");

		assertEquals(3, tree.size());
		assertTrue(tree.isAVL());

		tree.put(50, "d");
		tree.put(60, "e");
		tree.put(70, "f");

		assertEquals(6, tree.size());
		assertTrue(tree.isAVL());

		Iterator<Entry<Integer, String>> it = tree.iterator();
		Entry<Integer, String> entry = it.next();

		assertEquals(30, entry.key());
		assertEquals("a", entry.value());

		entry = it.next();
		assertEquals(40, entry.key());
		assertEquals("b", entry.value());

		entry = it.next();
		assertEquals(45, entry.key());
		assertEquals("c", entry.value());

		entry = it.next();
		assertEquals(50, entry.key());
		assertEquals("d", entry.value());

		entry = it.next();
		assertEquals(60, entry.key());
		assertEquals("e", entry.value());

		entry = it.next();
		assertEquals(70, entry.key());
		assertEquals("f", entry.value());

		assertFalse(it.hasNext());
	}

	@Test
	void RLRotationTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		tree.put(20, "a");
		tree.put(40, "b");
		tree.put(30, "c");

		assertEquals(3, tree.size());
		assertTrue(tree.isAVL());

		tree.put(60, "d");
		tree.put(50, "e");

		assertEquals(5, tree.size());
		assertTrue(tree.isAVL());

		tree.put(35, "f");

		assertEquals(6, tree.size());
		assertTrue(tree.isAVL());

		Iterator<Entry<Integer, String>> it = tree.iterator();
		Entry<Integer, String> entry = it.next();

		assertEquals(20, entry.key());
		assertEquals("a", entry.value());

		entry = it.next();
		assertEquals(30, entry.key());
		assertEquals("c", entry.value());

		entry = it.next();
		assertEquals(35, entry.key());
		assertEquals("f", entry.value());

		entry = it.next();
		assertEquals(40, entry.key());
		assertEquals("b", entry.value());

		entry = it.next();
		assertEquals(50, entry.key());
		assertEquals("e", entry.value());

		entry = it.next();
		assertEquals(60, entry.key());
		assertEquals("d", entry.value());

		assertFalse(it.hasNext());
	}

	@Test
	void LRRotationTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		tree.put(60, "a");
		tree.put(40, "b");
		tree.put(50, "c");

		assertEquals(3, tree.size());
		assertTrue(tree.isAVL());

		tree.put(20, "d");
		tree.put(30, "e");

		assertEquals(5, tree.size());
		assertTrue(tree.isAVL());

		tree.put(45, "f");

		assertEquals(6, tree.size());
		assertTrue(tree.isAVL());

		Iterator<Entry<Integer, String>> it = tree.iterator();
		Entry<Integer, String> entry = it.next();

		assertEquals(20, entry.key());
		assertEquals("d", entry.value());

		entry = it.next();
		assertEquals(30, entry.key());
		assertEquals("e", entry.value());

		entry = it.next();
		assertEquals(40, entry.key());
		assertEquals("b", entry.value());

		entry = it.next();
		assertEquals(45, entry.key());
		assertEquals("f", entry.value());

		entry = it.next();
		assertEquals(50, entry.key());
		assertEquals("c", entry.value());

		entry = it.next();
		assertEquals(60, entry.key());
		assertEquals("a", entry.value());

		assertFalse(it.hasNext());
	}

	@Test
	void removeTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		assertNull(tree.remove(10));
		assertTrue(tree.isEmpty());
		assertEquals(0, tree.size());
		assertTrue(tree.isAVL());

		tree.put(10, "a");
		assertEquals("a", tree.remove(10));
		assertEquals(0, tree.size());
		assertTrue(tree.isEmpty());
		assertTrue(tree.isAVL());
		assertFalse(tree.iterator().hasNext());

		tree.put(30, "a");
		tree.put(15, "b");
		tree.put(50, "c");
		tree.put(10, "d");
		tree.put(20, "e");
		tree.put(40, "f");
		tree.put(60, "g");
		tree.put(5, "h");
		tree.put(25, "i");
		tree.put(35, "j");
		tree.put(55, "k");
		tree.put(70, "l");

		assertEquals(12, tree.size());
		assertTrue(tree.isAVL());

		assertNull(tree.remove(1));
		assertNull(tree.remove(99));
		assertNull(tree.remove(45));
		assertEquals(12, tree.size());
		assertTrue(tree.isAVL());

		assertEquals("h", tree.remove(5));
		assertNull(tree.get(5));
		assertEquals(11, tree.size());
		assertTrue(tree.isAVL());

		assertEquals("d", tree.remove(10));
		assertNull(tree.get(10));
		assertEquals(10, tree.size());
		assertTrue(tree.isAVL());

		assertEquals("a", tree.remove(30));
		assertNull(tree.get(30));
		assertEquals(9, tree.size());
		assertTrue(tree.isAVL());

		assertEquals("l", tree.remove(70));
		assertNull(tree.get(70));
		assertEquals(8, tree.size());
		assertTrue(tree.isAVL());

		assertEquals(new Entry<>(15, "b"), tree.minEntry());
		assertEquals(new Entry<>(60, "g"), tree.maxEntry());

		AVLTreeTestClass<Integer, String> tree2 = new AVLTreeTestClass<>();
		tree2.put(30, "a");
		tree2.put(15, "b");
		tree2.put(50, "c");
		assertTrue(tree2.iterator().hasNext());
		
		assertEquals("a", tree2.remove(30));
		assertEquals("b", tree2.remove(15));
		assertEquals("c", tree2.remove(50));
		
		assertTrue(tree2.isEmpty());
		assertEquals(0, tree2.size());
		assertTrue(tree2.isAVL());
		assertFalse(tree2.iterator().hasNext());
		
		assertThrows(EmptyMapException.class, tree2::minEntry);
		assertThrows(EmptyMapException.class, tree2::maxEntry);
	}

	@Test
	void maxEntryTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		assertThrows(EmptyMapException.class, tree::maxEntry);

		tree.put(30, "a");
		assertEquals(new Entry<Integer, String>(30, "a"), tree.maxEntry());

		tree.put(40, "b");
		assertEquals(new Entry<Integer, String>(40, "b"), tree.maxEntry());

		tree.put(45, "c");
		assertEquals(new Entry<Integer, String>(45, "c"), tree.maxEntry());

		tree.put(10, "d");
		assertEquals(new Entry<Integer, String>(45, "c"), tree.maxEntry());

		tree.put(50, "e");
		assertEquals(new Entry<Integer, String>(50, "e"), tree.maxEntry());

		tree.put(20, "f");
		assertEquals(new Entry<Integer, String>(50, "e"), tree.maxEntry());

		tree.put(50, "E");
		assertEquals(new Entry<Integer, String>(50, "E"), tree.maxEntry());
	}

	@Test
	void minEntryTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		assertThrows(EmptyMapException.class, tree::minEntry);

		tree.put(30, "a");
		assertEquals(new Entry<Integer, String>(30, "a"), tree.minEntry());

		tree.put(40, "b");
		assertEquals(new Entry<Integer, String>(30, "a"), tree.minEntry());

		tree.put(45, "c");
		assertEquals(new Entry<Integer, String>(30, "a"), tree.minEntry());

		tree.put(10, "d");
		assertEquals(new Entry<Integer, String>(10, "d"), tree.minEntry());

		tree.put(50, "e");
		assertEquals(new Entry<Integer, String>(10, "d"), tree.minEntry());

		tree.put(20, "f");
		assertEquals(new Entry<Integer, String>(10, "d"), tree.minEntry());

		tree.put(5, "g");
		assertEquals(new Entry<Integer, String>(5, "g"), tree.minEntry());

		tree.put(5, "G");
		assertEquals(new Entry<Integer, String>(5, "G"), tree.minEntry());

	}

	@Test
	void iteratorTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		Iterator<Entry<Integer, String>> it = tree.iterator();
		assertFalse(it.hasNext());
		assertThrows(NoSuchElementException.class, it::next);

		it.rewind();
		assertFalse(it.hasNext());
		assertThrows(NoSuchElementException.class, it::next);

		assertNull(tree.put(50, "a"));
		assertNull(tree.put(25, "b"));
		assertNull(tree.put(75, "c"));
		assertNull(tree.put(20, "d"));
		assertNull(tree.put(30, "e"));
		assertNull(tree.put(70, "f"));
		assertNull(tree.put(80, "g"));

		Iterator<Entry<Integer, String>> it2 = tree.iterator();
		assertTrue(it2.hasNext());
		Entry<Integer, String> entry = it2.next();
		assertEquals(20, entry.key());
		assertEquals("d", entry.value());

		entry = it2.next();
		assertEquals(25, entry.key());
		assertEquals("b", entry.value());

		entry = it2.next();
		assertEquals(30, entry.key());
		assertEquals("e", entry.value());

		entry = it2.next();
		assertEquals(50, entry.key());
		assertEquals("a", entry.value());

		entry = it2.next();
		assertEquals(70, entry.key());
		assertEquals("f", entry.value());

		entry = it2.next();
		assertEquals(75, entry.key());
		assertEquals("c", entry.value());

		entry = it2.next();
		assertEquals(80, entry.key());
		assertEquals("g", entry.value());

		assertFalse(it2.hasNext());
		assertThrows(NoSuchElementException.class, it2::next);
		it2.rewind();

		assertTrue(it2.hasNext());
		entry = it2.next();
		assertEquals(20, entry.key());
		assertEquals("d", entry.value());

		entry = it2.next();
		assertEquals(25, entry.key());
		assertEquals("b", entry.value());

		it2.rewind();
		assertTrue(it2.hasNext());
		entry = it2.next();
		assertEquals(20, entry.key());
		assertEquals("d", entry.value());

		entry = it2.next();
		assertEquals(25, entry.key());
		assertEquals("b", entry.value());

		entry = it2.next();
		assertEquals(30, entry.key());
		assertEquals("e", entry.value());

		entry = it2.next();
		assertEquals(50, entry.key());
		assertEquals("a", entry.value());

		entry = it2.next();
		assertEquals(70, entry.key());
		assertEquals("f", entry.value());

		entry = it2.next();
		assertEquals(75, entry.key());
		assertEquals("c", entry.value());

		entry = it2.next();
		assertEquals(80, entry.key());
		assertEquals("g", entry.value());

		assertFalse(it2.hasNext());
		assertThrows(NoSuchElementException.class, it2::next);
	}

	@Test
	void keysIteratorTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		Iterator<Integer> it = tree.keys();
		assertFalse(it.hasNext());
		assertThrows(NoSuchElementException.class, it::next);

		it.rewind();
		assertFalse(it.hasNext());
		assertThrows(NoSuchElementException.class, it::next);

		assertNull(tree.put(50, "a"));
		assertNull(tree.put(25, "b"));
		assertNull(tree.put(75, "c"));
		assertNull(tree.put(20, "d"));
		assertNull(tree.put(30, "e"));
		assertNull(tree.put(70, "f"));
		assertNull(tree.put(80, "g"));

		Iterator<Integer> it2 = tree.keys();
		assertTrue(it2.hasNext());
		int key = it2.next();
		assertEquals(20, key);

		key = it2.next();
		assertEquals(25, key);

		key = it2.next();
		assertEquals(30, key);

		key = it2.next();
		assertEquals(50, key);

		key = it2.next();
		assertEquals(70, key);

		key = it2.next();
		assertEquals(75, key);

		key = it2.next();
		assertEquals(80, key);

		assertFalse(it2.hasNext());
		assertThrows(NoSuchElementException.class, it2::next);
		it2.rewind();

		assertTrue(it2.hasNext());
		key = it2.next();
		assertEquals(20, key);

		key = it2.next();
		assertEquals(25, key);

		it2.rewind();
		assertTrue(it2.hasNext());
		key = it2.next();
		assertEquals(20, key);

		key = it2.next();
		assertEquals(25, key);

		key = it2.next();
		assertEquals(30, key);

		key = it2.next();
		assertEquals(50, key);

		key = it2.next();
		assertEquals(70, key);

		key = it2.next();
		assertEquals(75, key);

		key = it2.next();
		assertEquals(80, key);

		assertFalse(it2.hasNext());
		assertThrows(NoSuchElementException.class, it2::next);
	}

	@Test
	void valuesIteratorTest() {
		AVLTreeTestClass<Integer, String> tree = new AVLTreeTestClass<>();
		Iterator<String> it = tree.values();
		assertFalse(it.hasNext());
		assertThrows(NoSuchElementException.class, it::next);

		it.rewind();
		assertFalse(it.hasNext());
		assertThrows(NoSuchElementException.class, it::next);

		assertNull(tree.put(50, "a"));
		assertNull(tree.put(25, "b"));
		assertNull(tree.put(75, "c"));
		assertNull(tree.put(20, "d"));
		assertNull(tree.put(30, "e"));
		assertNull(tree.put(70, "f"));
		assertNull(tree.put(80, "g"));

		Iterator<String> it2 = tree.values();
		assertTrue(it2.hasNext());
		String value = it2.next();
		assertEquals("d", value);

		value = it2.next();
		assertEquals("b", value);

		value = it2.next();
		assertEquals("e", value);

		value = it2.next();
		assertEquals("a", value);

		value = it2.next();
		assertEquals("f", value);

		value = it2.next();
		assertEquals("c", value);

		value = it2.next();
		assertEquals("g", value);

		assertFalse(it2.hasNext());
		assertThrows(NoSuchElementException.class, it2::next);
		it2.rewind();

		assertTrue(it2.hasNext());
		value = it2.next();
		assertEquals("d", value);

		value = it2.next();
		assertEquals("b", value);

		it2.rewind();
		assertTrue(it2.hasNext());
		value = it2.next();
		assertEquals("d", value);

		value = it2.next();
		assertEquals("b", value);

		value = it2.next();
		assertEquals("e", value);

		value = it2.next();
		assertEquals("a", value);

		value = it2.next();
		assertEquals("f", value);

		value = it2.next();
		assertEquals("c", value);

		value = it2.next();
		assertEquals("g", value);

		assertFalse(it2.hasNext());
		assertThrows(NoSuchElementException.class, it2::next);
	}

}
