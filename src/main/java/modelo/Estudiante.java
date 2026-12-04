package modelo;
import estructuras.ListaEnlazada;import java.util.*;
/** Estudiante con arreglo nativo de notas y asociación por código de materia. */
public class Estudiante extends Persona{
 private int semestre;private final Double[][] notas=new Double[10][20];private final String[][] codigos=new String[10][20];private final ListaEnlazada<String> historial=new ListaEnlazada<>();
 public record NotaAnterior(int semestre,int columna,Double valor,String codigo){}
 public Estudiante(String n,String id,String e,int s){super(n,id,e);if(s<1||s>10)throw new IllegalArgumentException("Semestre debe estar entre 1 y 10");this.semestre=s;}
 public int getSemestre(){return semestre;}public void setSemestre(int s){if(s<1||s>10)throw new IllegalArgumentException("Semestre debe estar entre 1 y 10");semestre=s;}
 public ListaEnlazada<String> getHistorialMaterias(){return historial;}
 public Double[][] getNotas(){Double[][]c=new Double[10][20];for(int i=0;i<10;i++)c[i]=notas[i].clone();return c;}
 private int buscarColumna(int s,String codigo){for(int c=0;c<20;c++)if(codigo.equals(codigos[s-1][c]))return c;return -1;}
 public NotaAnterior registrarNota(int s,String codigo,double nota){validarNota(s,codigo,nota);int c=buscarColumna(s,codigo);if(c<0){for(c=0;c<20&&codigos[s-1][c]!=null;c++);if(c==20)throw new IllegalStateException("Maximo 20 materias por semestre");}NotaAnterior anterior=new NotaAnterior(s,c,notas[s-1][c],codigos[s-1][c]);codigos[s-1][c]=codigo;notas[s-1][c]=nota;if(!historial.contiene(codigo))historial.agregar(codigo);return anterior;}
 private void validarNota(int s,String codigo,double nota){if(s<1||s>10||codigo==null||codigo.isBlank()||!Double.isFinite(nota)||nota<0||nota>5)throw new IllegalArgumentException("Semestre, codigo o nota invalida");}
 public void restaurarNota(NotaAnterior a){int f=a.semestre()-1;notas[f][a.columna()]=a.valor();codigos[f][a.columna()]=a.codigo();reconstruirHistorial();}
 private void reconstruirHistorial(){ListaEnlazada<String> n=new ListaEnlazada<>();for(int s=0;s<10;s++)for(int c=0;c<20;c++)if(codigos[s][c]!=null&&!n.contiene(codigos[s][c]))n.agregar(codigos[s][c]);List<String>viejo=new ArrayList<>();for(String x:historial)viejo.add(x);for(String x:viejo)historial.eliminar(x);for(String x:n)historial.agregar(x);}
 public Double getNota(String codigo){Double nota=null;for(int s=0;s<10;s++)for(int c=0;c<20;c++)if(codigo.equals(codigos[s][c]))nota=notas[s][c];return nota;}
 public double promedioSemestre(int s){if(s<1||s>10)throw new IllegalArgumentException("Semestre invalido");double sum=0;int n=0;for(Double x:notas[s-1])if(x!=null){sum+=x;n++;}return n==0?0:sum/n;}
 public double promedioAcumulado(){double sum=0;int n=0;for(Double[]f:notas)for(Double x:f)if(x!=null){sum+=x;n++;}return n==0?0:sum/n;}
 public List<String> materiasReprobadas(){List<String>r=new ArrayList<>();for(int s=0;s<10;s++)for(int c=0;c<20;c++)if(notas[s][c]!=null&&notas[s][c]<3)r.add(codigos[s][c]+" (semestre "+(s+1)+"): "+notas[s][c]);return r;}
 public String reporteCompleto(){StringBuilder b=new StringBuilder(mostrarInformacion()).append("\n");int aprob=0,reprob=0;for(int s=0;s<10;s++){boolean tiene=false;for(int c=0;c<20;c++)if(notas[s][c]!=null){if(!tiene){b.append("\nSemestre ").append(s+1).append(":\n");tiene=true;}b.append("  ").append(codigos[s][c]).append(": ").append(notas[s][c]).append("\n");if(notas[s][c]>=3)aprob++;else reprob++;}if(tiene)b.append("  Promedio: ").append(String.format(Locale.US,"%.2f",promedioSemestre(s+1))).append("\n");}return b.append("\nPromedio acumulado: ").append(String.format(Locale.US,"%.2f",promedioAcumulado())).append("\nMaterias aprobadas: ").append(aprob).append("\nMaterias reprobadas: ").append(reprob).toString();}
 @Override public String mostrarInformacion(){return "ID: "+getId()+" | Nombre: "+getNombre()+" | Email: "+getEmail()+" | Semestre: "+semestre+" | Promedio acumulado: "+String.format(Locale.US,"%.2f",promedioAcumulado());}
}