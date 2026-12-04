package modelo;
import estructuras.ListaEnlazada;import java.util.ArrayList;import java.util.List;
public class Estudiante extends Persona{
 private int semestre;private final Double[][] notas=new Double[10][20];private final String[][] codigos=new String[10][20];private final ListaEnlazada<String> historial=new ListaEnlazada<>();
 public Estudiante(String n,String id,String email,int s){super(n,id,email);setSemestre(s);}public int getSemestre(){return semestre;}public void setSemestre(int s){if(s<1||s>10)throw new IllegalArgumentException("Semestre 1..10");semestre=s;}
 public ListaEnlazada<String> getHistorialMaterias(){return historial;}public Double[][] getNotas(){return notas;}
 public void registrarNota(int s,String codigo,double nota){if(s<1||s>10||nota<0||nota>5)throw new IllegalArgumentException("Semestre o nota invalida");int f=s-1;for(int c=0;c<20;c++)if(codigo.equals(codigos[f][c])){notas[f][c]=nota;return;}for(int c=0;c<20;c++)if(codigos[f][c]==null){codigos[f][c]=codigo;notas[f][c]=nota;if(!historial.contiene(codigo))historial.agregar(codigo);return;}throw new IllegalStateException("Maximo 20 materias por semestre");}
 public double promedioSemestre(int s){if(s<1||s>10)throw new IllegalArgumentException();double sum=0;int n=0;for(Double x:notas[s-1])if(x!=null){sum+=x;n++;}return n==0?0:sum/n;}
 public double promedioAcumulado(){double sum=0;int n=0;for(Double[] f:notas)for(Double x:f)if(x!=null){sum+=x;n++;}return n==0?0:sum/n;}
 public List<String> materiasReprobadas(){List<String>r=new ArrayList<>();for(int s=0;s<10;s++)for(int c=0;c<20;c++)if(notas[s][c]!=null&&notas[s][c]<3)r.add(codigos[s][c]+" (semestre "+(s+1)+"): "+notas[s][c]);return r;}
 @Override public String mostrarInformacion(){return "Estudiante: "+getNombre()+" | ID: "+getId()+" | "+getEmail()+" | Semestre: "+semestre+" | Promedio: "+String.format("%.2f",promedioAcumulado());}
}
