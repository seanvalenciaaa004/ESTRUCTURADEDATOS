import modelo.*;import servicios.*;import excepciones.*;import java.nio.file.*;import java.util.*;
/** Pruebas de regresion ejecutables sin dependencias externas. */
public class PruebasSistema{
 private static void comprobar(boolean ok,String mensaje){if(!ok)throw new AssertionError(mensaje);}
 public static void main(String[]args)throws Exception{
  SistemaAcademico s=new SistemaAcademico();Estudiante ana=new Estudiante("Ana Gomez","A1","ana@uni.edu",2),luis=new Estudiante("Luis Perez","L2","luis@uni.edu",1),marta=new Estudiante("Marta Diaz","M3","marta@uni.edu",1);s.registrarEstudiante(ana);s.registrarEstudiante(luis);s.registrarEstudiante(marta);
  s.crearMateria(new Materia("MAT1","Matematicas",1,3));s.inscribir("A1","MAT1");s.deshacer();comprobar(!s.buscarMateria("MAT1").estaInscrito("A1"),"Undo inscripcion");s.rehacer();comprobar(s.buscarMateria("MAT1").estaInscrito("A1"),"Redo inscripcion");
  try{s.inscribir("L2","MAT1");throw new AssertionError("Debio quedar en espera");}catch(CupoLlenoException esperado){}
  try{s.inscribir("M3","MAT1");throw new AssertionError("Debio quedar en espera");}catch(CupoLlenoException esperado){}
  comprobar(s.mostrarColaEspera("MAT1").equals(List.of("L2","M3")),"Cola FIFO");
  comprobar("L2".equals(s.cancelarInscripcion("A1","MAT1")),"Promocion automatica");comprobar(s.buscarMateria("MAT1").estaInscrito("L2"),"Inscrito promovido");
  s.deshacer();comprobar(s.buscarMateria("MAT1").estaInscrito("A1"),"Undo cancelacion restaura titular");comprobar(s.mostrarColaEspera("MAT1").equals(List.of("L2","M3")),"Undo devuelve promovido al frente");
  s.rehacer();comprobar(s.buscarMateria("MAT1").estaInscrito("L2"),"Redo cancelacion repite promocion");s.eliminarEstudiante("L2");comprobar(s.buscarMateria("MAT1").estaInscrito("M3"),"Eliminar inscrito promueve siguiente");s.deshacer();comprobar(s.buscarMateria("MAT1").estaInscrito("L2"),"Undo eliminacion restaura cupos");comprobar(s.mostrarColaEspera("MAT1").equals(List.of("M3")),"Undo eliminacion restaura cola");s.rehacer();comprobar(s.buscarMateria("MAT1").estaInscrito("M3"),"Redo eliminacion promueve siguiente");
  s.crearMateria(new Materia("PRE","Prerequisito",5,2));s.crearMateria(new Materia("AVZ","Avanzada",5,3));s.agregarPrerrequisito("AVZ","PRE");
  try{s.agregarPrerrequisito("PRE","AVZ");throw new AssertionError("Debe impedir ciclos");}catch(IllegalArgumentException esperado){}
  try{s.inscribir("A1","AVZ");throw new AssertionError("Debe exigir prerrequisito");}catch(PreRequisitoNoAprobadoException esperado){}
  s.registrarNota("A1",1,"PRE",4.0);comprobar(ana.getNota("PRE")==4.0,"Nota registrada");s.deshacer();comprobar(ana.getNota("PRE")==null,"Undo nota");s.rehacer();comprobar(ana.getNota("PRE")==4.0,"Redo nota");s.inscribir("A1","AVZ");
  Aula aula=new Aula("101",30);s.agregarAula(aula);s.reservarHorario("101",1,8,2);comprobar(!aula.consultarDisponibilidad(1,9),"Reserva");s.deshacer();comprobar(aula.consultarDisponibilidad(1,9),"Undo reserva");s.rehacer();comprobar(!aula.consultarDisponibilidad(1,9),"Redo reserva");s.liberarHorario("101",1,8,2);comprobar(aula.consultarDisponibilidad(1,9),"Liberar");s.deshacer();comprobar(!aula.consultarDisponibilidad(1,9),"Undo liberar");
  s.eliminarEstudiante("A1");try{s.buscarEstudiante("A1");throw new AssertionError("Eliminacion");}catch(EstudianteNoEncontradoException esperado){}s.deshacer();comprobar(s.buscarEstudiante("A1")==ana,"Undo eliminacion");s.rehacer();try{s.buscarEstudiante("A1");throw new AssertionError("Redo eliminacion");}catch(EstudianteNoEncontradoException esperado){}
  ServicioRutas rutas=new ServicioRutas();for(String b:List.of("Ingenieria","Biblioteca","Cafeteria","Rectoria","Laboratorios"))rutas.agregarEdificio(b);rutas.conectar("Ingenieria","Cafeteria",150);rutas.conectar("Cafeteria","Rectoria",180);comprobar(rutas.rutaMasCorta("Ingenieria","Rectoria").contains("330 metros"),"Dijkstra");
  SistemaAcademico lote=new SistemaAcademico();lote.registrarEstudiante(new Estudiante("Eva","E5","eva@uni.edu",1));lote.crearMateria(new Materia("CSV1","Carga",5,2));Path csv=Files.createTempFile("inscripciones",".csv");Files.writeString(csv,"E5,CSV1\nID_INEXISTENTE,CSV1\n");ProcesadorCSV.Resultado batch=new ProcesadorCSV().procesar(csv,lote);comprobar(batch.exitosas()==1&&batch.fallidas().size()==1,"Resumen batch");Files.deleteIfExists(csv);
  NavegadorReportes nav=new NavegadorReportes();nav.visitar("R1");nav.visitar("R2");comprobar(nav.atras().equals("R1"),"Navegacion atras");comprobar(nav.adelante().equals("R2"),"Navegacion adelante");
  System.out.println("OK: todas las pruebas de regresion fueron superadas.");
 }
}