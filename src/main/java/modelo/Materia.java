package modelo;
import estructuras.ListaEnlazada;import estructuras.Cola;import java.util.*;
/** Materia con prerrequisitos, cupos, inscritos y cola FIFO de espera. */
public class Materia{
 public record Estado(Set<String> inscritos,List<String> espera){}
 private final String codigo,nombre;private final int cupo,creditos;
 private final ListaEnlazada<String> prerrequisitos=new ListaEnlazada<>();
 private final LinkedHashSet<String> inscritos=new LinkedHashSet<>();private final Cola<String> espera=new Cola<>();
 public Materia(String c,String n,int cupo,int cr){if(c==null||c.isBlank()||n==null||n.isBlank()||cupo<1||cr<1)throw new IllegalArgumentException("Datos de materia invalidos");codigo=c.trim();nombre=n.trim();this.cupo=cupo;creditos=cr;}
 public String getCodigo(){return codigo;}public String getNombre(){return nombre;}public int getCreditos(){return creditos;}public int getCupo(){return cupo;}public int getCuposDisponibles(){return cupo-inscritos.size();}
 public ListaEnlazada<String> getPrerrequisitos(){return prerrequisitos;}public void agregarPrerrequisito(String c){if(!prerrequisitos.contiene(c))prerrequisitos.agregar(c);}
 public boolean inscribir(String id){if(inscritos.contains(id)||inscritos.size()>=cupo)return false;return inscritos.add(id);}
 public boolean retirar(String id){return inscritos.remove(id);}public boolean estaInscrito(String id){return inscritos.contains(id);}
 public Set<String> getInscritos(){return Collections.unmodifiableSet(inscritos);}
 public Cola<String> getEspera(){return espera;}public void agregarEspera(String id){if(!inscritos.contains(id)&&!espera.contiene(id))espera.encolar(id);}
 public boolean retirarEspera(String id){return espera.eliminar(id);}public List<String> listarEspera(){return espera.listar();}
 public String asignarSiguiente(){if(espera.estaVacia()||getCuposDisponibles()==0)return null;String id=espera.desencolar();inscritos.add(id);return id;}
 public void devolverAEsperaFrente(String id){if(inscritos.remove(id))espera.encolarFrente(id);}
 public boolean eliminarEstudiante(String id){boolean estaba=inscritos.remove(id);boolean esperaEliminada=espera.eliminar(id);if(estaba)asignarSiguiente();return estaba||esperaEliminada;}
 public Estado capturarEstado(){return new Estado(new LinkedHashSet<>(inscritos),espera.listar());}
 public void restaurarEstado(Estado estado){inscritos.clear();inscritos.addAll(estado.inscritos());while(!espera.estaVacia())espera.desencolar();for(String id:estado.espera())espera.encolar(id);}
}