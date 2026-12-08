package dataStructures;

import java.io.Serializable;

/**
 * Queue Abstract Data Type
 * Includes description of general methods for the Queue with the FIFO discipline.
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 *
 */
public interface Queue <E> extends Serializable {
    /**
     * Returns true iff the queue contains no elements.
     * @return true if the queue is empty, otherwise false
     */
    boolean isEmpty( );

    /**
     * Returns the number of elements in the queue.
     * @return the size of the queue
     */
    int size( );

    /**
     * Inserts the specified element at the rear of the queue.
     * @param element - the element to be inserted
     */
    void enqueue( E element );

    /**
     * Returns the element at the front of the queue.
     * @return the element at the front of the queue
     */
    E peek();
    /**
     * Removes and returns the element at the front of the queue.
     * @return the element that was at the front of the queue, and was removed
     */
    E dequeue( );
}
