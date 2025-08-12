import java.util.LinkedList;
import java.util.NoSuchElementException;


public class Queue<T> {
    private LinkedList<T> lista = new LinkedList<>();
    public void enqueue (T element){
        lista.addLast(element);
    }

    public T dequeue(){
        if(lista.isEmpty()){
            throw new NoSuchElementException("Kolejka jest pusta!");
        }
        return lista.removeFirst();
    }
    public T peek(){
        if (lista.isEmpty()){
            throw new NoSuchElementException();
        }
        return lista.getFirst();
    }
    public boolean isEmpty(){
        return lista.isEmpty();
    }
    public int size(){
        return lista.size();
    }

}
