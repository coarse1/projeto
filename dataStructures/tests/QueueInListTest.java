package dataStructures.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import dataStructures.Queue;
import dataStructures.QueueInList;
import dataStructures.exceptions.EmptyQueueException;

class QueueInListTest {

	@Test
	void testQueue() {
		Queue<String> q = new QueueInList<>();
		assertTrue(q.isEmpty());
		assertEquals(0, q.size());
		assertThrows(EmptyQueueException.class, q::dequeue);
		assertThrows(EmptyQueueException.class, q::peek);

		q.enqueue("a");
		assertFalse(q.isEmpty());
		assertEquals(1, q.size());
		assertEquals("a", q.peek());
		assertEquals("a", q.dequeue());
		
		assertTrue(q.isEmpty());
		assertEquals(0, q.size());
		assertThrows(EmptyQueueException.class, q::dequeue);
		assertThrows(EmptyQueueException.class, q::peek);
		
		q.enqueue("a");
		assertFalse(q.isEmpty());
		assertEquals(1, q.size());
		assertEquals("a", q.peek());
		
		q.enqueue("b");
		assertFalse(q.isEmpty());
		assertEquals(2, q.size());
		assertEquals("a", q.peek());
		
		q.enqueue("c");
		assertFalse(q.isEmpty());
		assertEquals(3, q.size());
		assertEquals("a", q.peek());
		
		q.enqueue("b");
		assertFalse(q.isEmpty());
		assertEquals(4, q.size());
		assertEquals("a", q.peek());
		
		q.enqueue("a");
		assertFalse(q.isEmpty());
		assertEquals(5, q.size());
		assertEquals("a", q.peek());
		
		assertEquals("a", q.dequeue());
		assertEquals(4, q.size());
		assertEquals("b", q.peek());
		
		assertEquals("b", q.dequeue());
		assertEquals(3, q.size());
		assertEquals("c", q.peek());
		
		q.enqueue("d");
		assertFalse(q.isEmpty());
		assertEquals(4, q.size());
		assertEquals("c", q.peek());
		
		q.enqueue(null);
		assertFalse(q.isEmpty());
		assertEquals(5, q.size());
		assertEquals("c", q.peek());
		
		
		assertEquals("c", q.dequeue());
		assertEquals(4, q.size());
		assertEquals("b", q.peek());
		assertFalse(q.isEmpty());
		
		assertEquals("b", q.dequeue());
		assertEquals(3, q.size());
		assertEquals("a", q.peek());
		assertFalse(q.isEmpty());
		
		assertEquals("a", q.dequeue());
		assertEquals(2, q.size());
		assertEquals("d", q.peek());
		assertFalse(q.isEmpty());
		
		assertEquals("d", q.dequeue());
		assertEquals(1, q.size());
		assertNull(q.peek());
		assertFalse(q.isEmpty());
		
		assertNull(q.dequeue());
		assertEquals(0, q.size());
		
		assertTrue(q.isEmpty());
		assertThrows(EmptyQueueException.class, q::dequeue);
		assertThrows(EmptyQueueException.class, q::peek);
	}

}
