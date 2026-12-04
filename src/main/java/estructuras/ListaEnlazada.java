package estructuras;
import java.util.Iterator;
import java.util.NoSuchElementException;
public class ListaEnlazada<T> implements Iterable<T>{
 private static class Nodo<E>{E dato;Nodo<E> sig;Nodo(E d){dato=d;}}
 private Nodo<T> cabeza;private int n;
 public void agregar(T d){Nodo<T>x=new Nodo<>(d);if(cabeza==null)cabeza=x;else{Nodo<T>p=cabeza;while(p.sig!=null)p=p.sig;p.sig=x;}n++;}
 public boolean contiene(T d){for(T x:this)if(x.equals(d))return true;return false;}
 public boolean eliminar(T d){Nodo<T>p=null,a=cabeza;while(a!=null){if(a.dato.equals(d)){if(p==null)cabeza=a.sig;else p.sig=a.sig;n--;return true;}p=a;a=a.sig;}return false;}
 public int size(){return n;}public boolean estaVacia(){return n==0;}
 public Iterator<T> iterator(){return new Iterator<>(){Nodo<T>a=cabeza;public boolean hasNext(){return a!=null;}public T next(){if(a==null)throw new NoSuchElementException();T d=a.dato;a=a.sig;return d;}};}
}
