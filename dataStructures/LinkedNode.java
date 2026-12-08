package dataStructures;
/**
 * Linked Node (with next)
 *
 * @author AED team
 * @version 1.0
 *
 * @param <E> Generic Element
 */
interface LinkedNode<E> extends InfoNode<E> {
    /**
     * Returns the "next" node that this node points to
     *
     * @return the "next" node 
     */
    LinkedNode<E> getNext( );

    /**
     * 
     * Sets the "next" node that this node points to.
     *
     * @param newNext - the new "next" node
     */
    void setNext(LinkedNode<E> newNext);
}
