package TDA;

import java.util.Iterator;

public class SinglyLinkedList<E> implements Iterable<E>{
    //------------- Clase Nodo Anidado -------------
    public static class Node<E>{
        private E element;           //referencia al elemento guardado en este nodo
        public Node<E> next;        //referencia al nodo subsecuente en la lista

        public Node(E e, Node<E> n){
            element = e;
            next = n;
        }

        public E getElement(){return element;}

        public Node<E> getNext(){return next;}

        public void setNext(Node<E> n) {next = n;}
    } //-------- Fin de la clase Nodo Anidado -----------

    //instancia de las variables de la SinglyLinkedList
    public Node<E> head = null;        //primer (cabeza-head) nodo de la lista(o null si esta vacia)
    public Node<E> tail = null;        //ultimo nodo de la lista(o null si esta vacia)
    private int size = 0;               //numero de nodos en la lista

    public SinglyLinkedList() { }       //construye una lista vacia inicial

    //metodos de acceso
    public int size() {return size;}
    public boolean isEmpty() {return size == 0;}

    public E first(){                   //retorna (pero no elimina) el primer elemento
        if(isEmpty()) return null;
        return head.getElement();
    }

    public E last(){                    //retorna (pero no elimina) el ultimo elemento
        if(isEmpty()) return null;
        return tail.getElement();
    }

    //Metodos para insertar(head y tail)
    public void addFirst(E e){          //aniade un elemento e al inicio de la lista
        head = new Node<>(e, head);     //crea y enlaza a un nuevo nodo
        if(size == 0)
            tail = head;                //caso especial: nuevo nodo tambien se convierte en tail
        size++;
    }

    public void addLast(E e){           //aniade un elemento e al final de la lista
        Node<E> newest = new Node<>(e, null);   //nodo estara eventualmente en tail
        if(isEmpty())
            head = newest;              //caso especial: previamente lista vacia
        else
            tail.setNext(newest);       //nuevo nodo despues de la tail existente
        tail = newest;                  //nuevo nodo se transforma en tail
        size++;
    }

    //Metodo para remover(head)
    public E removeFirst(){             //remueve y retorna el primer elemento
        if(isEmpty()) return null;      //nada que remover
        E answer = head.getElement();
        head = head.getNext();          //se convertira null si la lista tiene solo un nodo
        size--;
        if(size == 0)
            tail = null;                //caso especial porque la lista ahora esta vacia
        return answer;
    }
 // Implementar la interfaz Iterable
    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {

            private Node<E> current = head; // Comienza desde el head

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public E next() {
                E data = current.getElement();
                current = current.getNext();
                return data;
            }
        };
    }
}
