package estructuras;
import java.util.NoSuchElementException;
public class Cola<T>{
 private static class Nodo<E>{E d;Nodo<E>s;Nodo(E d){this.d=d;}}
 private Nodo<T> frente,fin;private int n;
 public void encolar(T d){Nodo<T>x=new Nodo<>(d);if(fin==null)frente=fin=x;else{fin.s=x;fin=x;}n++;}
 public T desencolar(){if(frente==null)throw new NoSuchElementException("Cola vacia");T d=frente.d;frente=frente.s;if(frente==null)fin=null;n--;return d;}
 public boolean estaVacia(){return n==0;}public int size(){return n;}
}
