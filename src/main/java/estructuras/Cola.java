package estructuras;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
/** Cola FIFO enlazada. */
public class Cola<T> {
 private static class Nodo<E>{E dato;Nodo<E> sig;Nodo(E d){dato=d;}}
 private Nodo<T> frente,fin;private int n;
 public void encolar(T d){Nodo<T>x=new Nodo<>(d);if(fin==null)frente=fin=x;else{fin.sig=x;fin=x;}n++;}
 public void encolarFrente(T d){Nodo<T>x=new Nodo<>(d);if(frente==null)frente=fin=x;else{x.sig=frente;frente=x;}n++;}
 public T desencolar(){if(frente==null)throw new NoSuchElementException("Cola vacia");T d=frente.dato;frente=frente.sig;if(frente==null)fin=null;n--;return d;}
 public T verFrente(){if(frente==null)throw new NoSuchElementException("Cola vacia");return frente.dato;}
 public boolean contiene(T d){for(T x:listar())if(x.equals(d))return true;return false;}
 public boolean eliminar(T d){Nodo<T>p=null,a=frente;while(a!=null){if(a.dato.equals(d)){if(p==null)frente=a.sig;else p.sig=a.sig;if(a==fin)fin=p;n--;return true;}p=a;a=a.sig;}return false;}
 public List<T> listar(){List<T>r=new ArrayList<>();for(Nodo<T>p=frente;p!=null;p=p.sig)r.add(p.dato);return List.copyOf(r);}
 public boolean estaVacia(){return n==0;}public int size(){return n;}
}