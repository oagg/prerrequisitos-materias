package TDA;

public interface Stack <E>{

    /*
     * Retorna el numero de elementos de la pila.
     */
    int size();

    /*
     * Prueba si la pila esta vacia.
     */
    boolean isEmpty();

    /*
     * Inserta el elemento en el elemento superior de la pila.
     */
    void push(E e);

    /*
     * Retorna pero no remueve el elemento superior de la pila.
     */
    E top();

    /*
     * Remueve y retorna el elemento superior de la pila.
     */
    E pop();
}
