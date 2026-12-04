package estructuras;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;
public class Pila<T>{private final ArrayDeque<T> datos=new ArrayDeque<>();public void apilar(T x){datos.push(x);}public T desapilar(){if(datos.isEmpty())throw new NoSuchElementException("Pila vacia");return datos.pop();}public boolean estaVacia(){return datos.isEmpty();}public int size(){return datos.size();}public void limpiar(){datos.clear();}}
