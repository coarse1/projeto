package dataStructures;

/**
 * Node Interface
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic element
 */

interface InfoNode<E> extends Node<E>{

    /**
     * Update the element in the node.
     * 
     * @param elem - new element to set the node to
     */
    void setElement(E elem);
}
