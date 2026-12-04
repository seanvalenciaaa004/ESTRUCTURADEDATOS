package modelo;
import excepciones.HorarioConflictivoException;
public class Aula{
 private final String nombre;private final int capacidad;private final boolean[][] horario=new boolean[7][24];
 public Aula(String n,int c){if(n==null||n.isBlank()||c<1)throw new IllegalArgumentException("Aula invalida");nombre=n;capacidad=c;}public String getNombre(){return nombre;}public int getCapacidad(){return capacidad;}
 private void validar(int d,int h,int dur){if(d<0||d>6||h<0||dur<1||h+dur>24)throw new IllegalArgumentException("Rango horario invalido");}
 public boolean consultarDisponibilidad(int d,int h){validar(d,h,1);return !horario[d][h];}
 public void reservar(int d,int h,int dur)throws HorarioConflictivoException{validar(d,h,dur);for(int x=h;x<h+dur;x++)if(horario[d][x])throw new HorarioConflictivoException("Horario ocupado: dia "+d+", hora "+x);for(int x=h;x<h+dur;x++)horario[d][x]=true;}
 public void liberar(int d,int h,int dur){validar(d,h,dur);for(int x=h;x<h+dur;x++)horario[d][x]=false;}
}
