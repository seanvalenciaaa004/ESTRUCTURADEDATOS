package servicios;
import modelo.*;import estructuras.Pila;import excepciones.*;import java.util.*;
/** Fachada de dominio. Centraliza reglas y comandos reversibles. */
public class SistemaAcademico{
 private final Map<String,Estudiante> estudiantes=new HashMap<>();
 private final Map<String,Materia> materias=new HashMap<>();
 private final TreeMap<String,Aula> aulas=new TreeMap<>();
 private final Facultad[] facultades=new Facultad[5];
 private final Pila<Accion> pilaDeshacer=new Pila<>(),pilaRehacer=new Pila<>();
 private final ServicioRutas rutas=new ServicioRutas();

 public void registrarEstudiante(Estudiante e){Objects.requireNonNull(e);if(estudiantes.putIfAbsent(e.getId(),e)!=null)throw new IllegalArgumentException("ID ya registrado: "+e.getId());}
 public Estudiante buscarEstudiante(String id)throws EstudianteNoEncontradoException{Estudiante e=estudiantes.get(id);if(e==null)throw new EstudianteNoEncontradoException("No existe estudiante con ID: "+id);return e;}
 public Collection<Estudiante> listarEstudiantes(){return List.copyOf(estudiantes.values());}
 public void eliminarEstudiante(String id)throws EstudianteNoEncontradoException{
  Estudiante e=buscarEstudiante(id);Map<Materia,Materia.Estado> estados=new LinkedHashMap<>();
  for(Materia m:materias.values()){Materia.Estado antes=m.capturarEstado();if(antes.inscritos().contains(id)||antes.espera().contains(id)){estados.put(m,antes);m.eliminarEstudiante(id);}}
  estudiantes.remove(id);
  registrarAccion(new Accion(){
   public void deshacer(){estudiantes.put(id,e);for(Map.Entry<Materia,Materia.Estado>x:estados.entrySet())x.getKey().restaurarEstado(x.getValue());}
   public void rehacer(){estudiantes.remove(id);for(Materia m:estados.keySet())m.eliminarEstudiante(id);}
   public String descripcion(){return "Eliminar estudiante "+id;}
  });
 }
 public void crearMateria(Materia m){Objects.requireNonNull(m);if(materias.putIfAbsent(m.getCodigo(),m)!=null)throw new IllegalArgumentException("Materia duplicada: "+m.getCodigo());}
 public Materia buscarMateria(String c){Materia m=materias.get(c);if(m==null)throw new IllegalArgumentException("Materia inexistente: "+c);return m;}
 public Collection<Materia> listarMaterias(){return List.copyOf(materias.values());}
 public void agregarPrerrequisito(String codigo,String requisito){Materia m=buscarMateria(codigo);Materia p=buscarMateria(requisito);if(codigo.equals(requisito)||alcanza(requisito,codigo,new HashSet<>()))throw new IllegalArgumentException("El prerrequisito produciria un ciclo");if(!m.getPrerrequisitos().contiene(requisito))m.agregarPrerrequisito(requisito);}
 private boolean alcanza(String actual,String objetivo,Set<String>visitados){if(actual.equals(objetivo))return true;if(!visitados.add(actual))return false;for(String p:buscarMateria(actual).getPrerrequisitos())if(alcanza(p,objetivo,visitados))return true;return false;}
 public void inscribir(String id,String codigo)throws Exception{
  Estudiante e=buscarEstudiante(id);Materia m=buscarMateria(codigo);
  for(String p:m.getPrerrequisitos()){Double nota=e.getNota(p);if(nota==null||nota<3.0)throw new PreRequisitoNoAprobadoException("Debe aprobar "+p+" con nota minima 3.0");}
  if(m.estaInscrito(id)||m.getEspera().contiene(id))throw new IllegalArgumentException("El estudiante ya esta inscrito o en espera");
  if(!m.inscribir(id)){m.agregarEspera(id);throw new CupoLlenoException("Materia llena: "+id+" agregado a la cola de espera");}
  registrarAccion(new Accion(){public void deshacer(){m.retirar(id);}public void rehacer(){if(!m.inscribir(id))throw new IllegalStateException("No hay cupo para rehacer inscripcion");}public String descripcion(){return "Inscribir "+id+" en "+codigo;}});
 }
 public String cancelarInscripcion(String id,String codigo){
  Materia m=buscarMateria(codigo);if(!m.retirar(id))throw new IllegalArgumentException("El estudiante no estaba inscrito en "+codigo);
  String promovido=m.asignarSiguiente();
  registrarAccion(new Accion(){
   public void deshacer(){if(promovido!=null){m.retirar(promovido);m.getEspera().encolarFrente(promovido);}if(!m.inscribir(id))throw new IllegalStateException("No se pudo restaurar la inscripcion");}
   public void rehacer(){m.retirar(id);if(promovido!=null){m.getEspera().eliminar(promovido);if(!m.inscribir(promovido))throw new IllegalStateException("No se pudo promover al estudiante en espera");}}
   public String descripcion(){return "Cancelar "+id+" de "+codigo;}
  });
  return promovido;
 }
 public List<String> mostrarPrerrequisitos(String codigo){List<String>r=new ArrayList<>();for(String p:buscarMateria(codigo).getPrerrequisitos())r.add(p);return List.copyOf(r);}
 public List<String> mostrarColaEspera(String codigo){return buscarMateria(codigo).listarEspera();}
 public void agregarAula(Aula a){if(aulas.putIfAbsent(a.getNombre(),a)!=null)throw new IllegalArgumentException("Aula ya existe");}
 public Aula buscarAula(String nombre){Aula a=aulas.get(nombre);if(a==null)throw new IllegalArgumentException("Aula no encontrada: "+nombre);return a;}
 public TreeMap<String,Aula> getAulas(){return new TreeMap<>(aulas);}
 public void agregarFacultad(int i,Facultad f){if(i<0||i>=facultades.length)throw new IndexOutOfBoundsException("Indice permitido: 0..4");facultades[i]=Objects.requireNonNull(f);}
 public Facultad[] getFacultades(){return facultades.clone();}
 public ServicioRutas getRutas(){return rutas;}
 public void reservarHorario(String aula,int dia,int hora,int duracion)throws HorarioConflictivoException{
  Aula a=buscarAula(aula);a.reservar(dia,hora,duracion);
  registrarAccion(new Accion(){public void deshacer(){a.liberar(dia,hora,duracion);}public void rehacer(){try{a.reservar(dia,hora,duracion);}catch(HorarioConflictivoException ex){throw new IllegalStateException(ex.getMessage(),ex);}}public String descripcion(){return "Reservar aula "+aula;}});
 }
 public void liberarHorario(String aula,int dia,int hora,int duracion){
  Aula a=buscarAula(aula);boolean[]prev=new boolean[duracion];for(int i=0;i<duracion;i++)prev[i]=a.estaReservado(dia,hora+i);a.liberar(dia,hora,duracion);
  registrarAccion(new Accion(){public void deshacer(){for(int i=0;i<duracion;i++)a.establecerEstado(dia,hora+i,prev[i]);}public void rehacer(){a.liberar(dia,hora,duracion);}public String descripcion(){return "Liberar horario de aula "+aula;}});
 }
 public void registrarNota(String id,int semestre,String codigo,double nota)throws EstudianteNoEncontradoException{
  Estudiante e=buscarEstudiante(id);buscarMateria(codigo);Estudiante.NotaAnterior anterior=e.registrarNota(semestre,codigo,nota);
  registrarAccion(new Accion(){public void deshacer(){e.restaurarNota(anterior);}public void rehacer(){e.registrarNota(semestre,codigo,nota);}public String descripcion(){return "Registrar nota "+codigo+" para "+id;}});
 }
 private void registrarAccion(Accion a){pilaDeshacer.apilar(a);pilaRehacer.limpiar();}
 public String deshacer()throws PilaDeshacerVaciaException{if(pilaDeshacer.estaVacia())throw new PilaDeshacerVaciaException("No hay operaciones para deshacer");Accion a=pilaDeshacer.desapilar();a.deshacer();pilaRehacer.apilar(a);return a.descripcion();}
 public String rehacer()throws PilaDeshacerVaciaException{if(pilaRehacer.estaVacia())throw new PilaDeshacerVaciaException("No hay operaciones para rehacer");Accion a=pilaRehacer.desapilar();a.rehacer();pilaDeshacer.apilar(a);return a.descripcion();}
}