import java.util.LinkedList;
import java.util.Iterator;
import java.util.NoSuchElementException;


public class Stack <T> implements Iterable<T> {
    private LinkedList<T> lista = new LinkedList<>();
     @Override
     public Iterator<T> iterator(){
    return lista.iterator();
    }

    public void push(T element){
         lista.addFirst(element);
    }

    public T pop(){
        if(lista.isEmpty()){
            throw new NoSuchElementException();
        }
        return lista.removeFirst();
    }


    public T peek(){
        if(lista.isEmpty()){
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
