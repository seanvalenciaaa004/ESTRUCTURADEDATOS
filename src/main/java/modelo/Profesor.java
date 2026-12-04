package modelo;
/** Profesor: segunda subclase concreta de Persona. */
public class Profesor extends Persona{
 private final String departamento;private final double salario;
 public Profesor(String n,String id,String e,String d,double s){super(n,id,e);if(d==null||d.isBlank()||s<0)throw new IllegalArgumentException("Departamento o salario invalido");departamento=d;salario=s;}
 public Profesor(String n,String id,String e,String d){this(n,id,e,d,0);}
 public String getDepartamento(){return departamento;}public double getSalario(){return salario;}
 @Override public String mostrarInformacion(){return "Profesor: "+getNombre()+" | "+getId()+" | "+departamento+" | Salario: "+salario;}
}