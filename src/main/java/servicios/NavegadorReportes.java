package servicios;
import estructuras.Pila;
/** Historial bidireccional de reportes vistos. */
public class NavegadorReportes{
 private final Pila<String>atras=new Pila<>(),adelante=new Pila<>();private String actual;
 public void visitar(String r){if(r==null)throw new IllegalArgumentException("Reporte nulo");if(actual!=null)atras.apilar(actual);actual=r;adelante.limpiar();}
 public String atras(){if(atras.estaVacia())return "No hay reportes anteriores";adelante.apilar(actual);actual=atras.desapilar();return actual;}
 public String adelante(){if(adelante.estaVacia())return "No hay reportes siguientes";atras.apilar(actual);actual=adelante.desapilar();return actual;}
 public String getActual(){return actual;}
}