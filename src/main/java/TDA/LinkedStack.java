package TDA;

public class LinkedStack <E> implements Stack<E>{

    private SinglyLinkedList<E> list = new SinglyLinkedList<>(); //una lista vacia

    public LinkedStack() { }; //nueva pila esta en la lista vacia inicial

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public void push(E element) {
        list.addFirst(element);
    }

    @Override
    public E top() {
        return list.first();
    }

    @Override
    public E pop() {
        return list.removeFirst();
    }

    public void transfer(Stack<E> S, Stack<E> T) {
        while(!S.isEmpty()) {
            T.push(S.pop());
        }
    }
}
