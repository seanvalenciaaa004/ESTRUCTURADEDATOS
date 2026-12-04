package servicios;
import modelo.*;import estructuras.Pila;import excepciones.*;import java.util.*;
public class SistemaAcademico{
 private final HashMap<String,Estudiante> estudiantes=new HashMap<>();private final HashMap<String,Materia> materias=new HashMap<>();private final TreeMap<String,Aula>aulas=new TreeMap<>();private final Facultad[]facultades=new Facultad[5];private final Pila<Runnable>undo=new Pila<>(),redo=new Pila<>();private final ServicioRutas rutas=new ServicioRutas();
 public void registrarEstudiante(Estudiante e){if(estudiantes.putIfAbsent(e.getId(),e)!=null)throw new IllegalArgumentException("ID duplicado");}
 public Estudiante buscarEstudiante(String id)throws EstudianteNoEncontradoException{Estudiante e=estudiantes.get(id);if(e==null)throw new EstudianteNoEncontradoException("No existe estudiante con ID: "+id);return e;}
 public Collection<Estudiante>listarEstudiantes(){return List.copyOf(estudiantes.values());}
 public void eliminarEstudiante(String id)throws EstudianteNoEncontradoException{Estudiante e=buscarEstudiante(id);estudiantes.remove(id);undo.apilar(()->estudiantes.put(id,e));redo.limpiar();}
 public void crearMateria(Materia m){if(materias.putIfAbsent(m.getCodigo(),m)!=null)throw new IllegalArgumentException("Materia duplicada");}
 public Materia buscarMateria(String c){Materia m=materias.get(c);if(m==null)throw new IllegalArgumentException("Materia inexistente: "+c);return m;}
 public void agregarPrerrequisito(String c,String p){Materia m=buscarMateria(c);buscarMateria(p);if(c.equals(p))throw new IllegalArgumentException("Autorrequisito invalido");m.agregarPrerrequisito(p);}
 public void inscribir(String id,String c)throws Exception{Estudiante e=buscarEstudiante(id);Materia m=buscarMateria(c);for(String p:m.getPrerrequisitos())if(!e.getHistorialMaterias().contiene(p)||e.promedioAcumulado()<3)throw new PreRequisitoNoAprobadoException("No ha aprobado "+p);if(m.estaInscrito(id))throw new IllegalArgumentException("Ya inscrito");if(!m.inscribir(id)){m.getEspera().encolar(id);throw new CupoLlenoException("Materia llena; agregado a espera");}undo.apilar(()->m.retirar(id));redo.limpiar();}
 public void cancelarInscripcion(String id,String c)throws Exception{Materia m=buscarMateria(c);if(!m.retirar(id))throw new IllegalArgumentException("Inscripcion inexistente");String siguiente=m.asignarSiguiente();undo.apilar(()->{if(siguiente!=null)m.retirar(siguiente);m.inscribir(id);});redo.limpiar();}
 public void agregarAula(Aula a){aulas.put(a.getNombre(),a);}public TreeMap<String,Aula>getAulas(){return new TreeMap<>(aulas);}public void agregarFacultad(int i,Facultad f){facultades[i]=f;}public Facultad[]getFacultades(){return facultades.clone();}public ServicioRutas getRutas(){return rutas;}
 public void deshacer()throws PilaDeshacerVaciaException{if(undo.estaVacia())throw new PilaDeshacerVaciaException("No hay operaciones para deshacer");Runnable r=undo.desapilar();r.run();redo.apilar(r);}public void rehacer()throws PilaDeshacerVaciaException{if(redo.estaVacia())throw new PilaDeshacerVaciaException("No hay operaciones para rehacer");Runnable r=redo.desapilar();r.run();undo.apilar(r);}
}
