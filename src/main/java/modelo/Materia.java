package modelo;
import estructuras.ListaEnlazada;import estructuras.Cola;import java.util.LinkedHashSet;import java.util.Set;
public class Materia{
 private final String codigo,nombre;private final int cupo,creditos;private final ListaEnlazada<String> prerrequisitos=new ListaEnlazada<>();private final Set<String> inscritos=new LinkedHashSet<>();private final Cola<String> espera=new Cola<>();
 public Materia(String c,String n,int cupo,int creditos){if(c==null||c.isBlank()||n==null||n.isBlank()||cupo<1||creditos<1)throw new IllegalArgumentException("Materia invalida");codigo=c;nombre=n;this.cupo=cupo;this.creditos=creditos;}
 public String getCodigo(){return codigo;}public String getNombre(){return nombre;}public int getCreditos(){return creditos;}public ListaEnlazada<String> getPrerrequisitos(){return prerrequisitos;}public void agregarPrerrequisito(String c){if(!prerrequisitos.contiene(c))prerrequisitos.agregar(c);}
 public boolean inscribir(String id){if(inscritos.size()>=cupo)return false;return inscritos.add(id);}public boolean retirar(String id){return inscritos.remove(id);}public boolean estaInscrito(String id){return inscritos.contains(id);}public Cola<String> getEspera(){return espera;}public int getCuposDisponibles(){return cupo-inscritos.size();}
 public String asignarSiguiente(){if(espera.estaVacia()||getCuposDisponibles()==0)return null;String id=espera.desencolar();inscritos.add(id);return id;}
}
