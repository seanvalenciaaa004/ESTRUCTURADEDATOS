package principal;
import modelo.*;import servicios.*;import excepciones.*;import java.nio.file.Path;import java.util.*;
/** Interfaz de consola: expone las 22 opciones del enunciado. */
public class Main{
 private static final Scanner in=new Scanner(System.in);private static final SistemaAcademico sistema=new SistemaAcademico();private static final NavegadorReportes navegador=new NavegadorReportes();
 public static void main(String[]args){cargarCampus();int opcion=0;while(opcion!=22){mostrarMenu();try{opcion=leerEntero("Seleccione una opcion: ");ejecutar(opcion);}catch(Exception e){System.out.println("Error: "+e.getClass().getSimpleName()+" - "+e.getMessage());}}System.out.println("Programa finalizado.");}
 private static void cargarCampus(){String[]b={"Ingenieria","Biblioteca","Cafeteria","Rectoria","Laboratorios"};for(String x:b)sistema.getRutas().agregarEdificio(x);sistema.getRutas().conectar("Ingenieria","Cafeteria",150);sistema.getRutas().conectar("Cafeteria","Rectoria",180);sistema.getRutas().conectar("Ingenieria","Biblioteca",220);sistema.getRutas().conectar("Biblioteca","Rectoria",260);}
 private static void mostrarMenu(){System.out.println("\\n============================================================\\n PLANIFICACION ACADEMICA - SISTEMA UNIVERSITARIO\\n============================================================\\nGESTION DE ESTUDIANTES\\n1. Registrar estudiante\\n2. Buscar estudiante por ID\\n3. Listar todos los estudiantes\\n4. Eliminar estudiante\\n\\nGESTION DE MATERIAS\\n5. Crear materia\\n6. Agregar pre-requisito\\n7. Mostrar pre-requisitos\\n8. Inscribir estudiante\\n9. Cancelar inscripcion\\n10. Mostrar cola de espera\\n\\nGESTION DE HORARIOS\\n11. Reservar horario en aula\\n12. Liberar horario\\n13. Consultar disponibilidad\\n\\nRUTAS ENTRE EDIFICIOS\\n14. Agregar conexion entre edificios\\n15. Calcular ruta mas corta\\n\\nREPORTES ACADEMICOS\\n16. Registrar nota\\n17. Ver reporte academico\\n18. Navegador de reportes (atras/adelante)\\n\\nDESHACER / REHACER\\n19. Deshacer ultima operacion\\n20. Rehacer ultima operacion\\n\\nPROCESAMIENTO POR LOTES\\n21. Procesar archivo CSV\\n22. Salir");}
 private static String leer(String m){System.out.print(m);return in.nextLine().trim();}
 private static int leerEntero(String m){while(true){try{return Integer.parseInt(leer(m));}catch(NumberFormatException e){System.out.println("Ingrese un numero entero valido.");}}}
 private static double leerDecimal(String m){while(true){try{return Double.parseDouble(leer(m));}catch(NumberFormatException e){System.out.println("Ingrese un numero valido.");}}}
 private static Aula obtenerAula()throws Exception{String n=leer("Nombre del aula: ");try{return sistema.buscarAula(n);}catch(IllegalArgumentException e){int c=leerEntero("Aula nueva. Capacidad: ");Aula a=new Aula(n,c);sistema.agregarAula(a);return a;}}
 private static void ejecutar(int o)throws Exception{switch(o){
  case 1->{String id=leer("ID: "),nombre=leer("Nombre: "),email=leer("Email: ");int sem=leerEntero("Semestre actual (1-10): ");sistema.registrarEstudiante(new Estudiante(nombre,id,email,sem));System.out.println("Estudiante registrado exitosamente.");}
  case 2->System.out.println(sistema.buscarEstudiante(leer("ID: ")).mostrarInformacion());
  case 3->{for(Estudiante e:sistema.listarEstudiantes())System.out.println(e.mostrarInformacion());}
  case 4->{String id=leer("ID a eliminar: ");sistema.eliminarEstudiante(id);System.out.println("Estudiante eliminado. Puede deshacer esta operacion.");}
  case 5->{Materia m=new Materia(leer("Codigo: "),leer("Nombre: "),leerEntero("Cupos maximos: "),leerEntero("Creditos: "));sistema.crearMateria(m);System.out.println("Materia creada.");}
  case 6->{sistema.agregarPrerrequisito(leer("Codigo de materia: "),leer("Codigo de prerrequisito: "));System.out.println("Prerrequisito agregado.");}
  case 7->{String c=leer("Codigo de materia: ");List<String>p=sistema.mostrarPrerrequisitos(c);System.out.println(p.isEmpty()?"La materia no tiene prerrequisitos.":p);}
  case 8->{sistema.inscribir(leer("ID estudiante: "),leer("Codigo materia: "));System.out.println("Inscripcion exitosa.");}
  case 9->{String p=sistema.cancelarInscripcion(leer("ID estudiante: "),leer("Codigo materia: "));System.out.println("Cancelacion exitosa.");if(p!=null)System.out.println("Cupo asignado automaticamente al estudiante en espera: "+p);}
  case 10->{String c=leer("Codigo materia: ");List<String>q=sistema.mostrarColaEspera(c);if(q.isEmpty())throw new ColaDeEsperaVaciaException("No hay estudiantes en espera para "+c);for(int i=0;i<q.size();i++)System.out.println("Posicion "+(i+1)+": "+q.get(i));}
  case 11->{Aula a=obtenerAula();int d=leerEntero("Dia (0=Domingo ... 6=Sabado): "),h=leerEntero("Hora (0-23): "),dur=leerEntero("Duracion en horas: ");sistema.reservarHorario(a.getNombre(),d,h,dur);System.out.println("Reserva exitosa.");}
  case 12->{Aula a=sistema.buscarAula(leer("Aula: "));int d=leerEntero("Dia (0-6): "),h=leerEntero("Hora (0-23): "),dur=leerEntero("Duracion: ");sistema.liberarHorario(a.getNombre(),d,h,dur);System.out.println("Horario liberado.");}
  case 13->{Aula a=sistema.buscarAula(leer("Aula: "));int d=leerEntero("Dia (0-6): "),h=leerEntero("Hora (0-23): ");System.out.println(a.consultarDisponibilidad(d,h)?"Disponible":"Ocupado");}
  case 14->{String a=leer("Edificio origen: "),b=leer("Edificio destino: ");sistema.getRutas().conectar(a,b,leerEntero("Distancia en metros: "));System.out.println("Conexion registrada.");}
  case 15->System.out.println(sistema.getRutas().rutaMasCorta(leer("Origen: "),leer("Destino: ")));
  case 16->{String id=leer("ID estudiante: ");int s=leerEntero("Semestre: ");String c=leer("Codigo de materia: ");double n=leerDecimal("Nota (0.0 a 5.0): ");sistema.registrarNota(id,s,c,n);System.out.println("Nota registrada.");}
  case 17->{String r=sistema.buscarEstudiante(leer("ID estudiante: ")).reporteCompleto();navegador.visitar(r);System.out.println(r);}
  case 18->{String d=leer("Escriba A para atras o D para adelante: ");System.out.println(d.equalsIgnoreCase("A")?navegador.atras():d.equalsIgnoreCase("D")?navegador.adelante():"Opcion invalida");}
  case 19->System.out.println("Operacion deshecha: "+sistema.deshacer());
  case 20->System.out.println("Operacion rehecha: "+sistema.rehacer());
  case 21->{Path p=Path.of(leer("Ruta del archivo CSV: "));ProcesadorCSV.Resultado r=new ProcesadorCSV().procesar(p,sistema);System.out.println("Inscripciones exitosas: "+r.exitosas());System.out.println("Inscripciones fallidas: "+r.fallidas().size());for(String e:r.fallidas())System.out.println(" - "+e);}
  case 22->{}
  default->System.out.println("Opcion no valida.");
 }}
}