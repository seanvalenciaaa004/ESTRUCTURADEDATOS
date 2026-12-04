package modelo;
public class Profesor extends Persona {
 private final String departamento;
 public Profesor(String n,String id,String e,String d){super(n,id,e);departamento=d;}
 @Override public String mostrarInformacion(){return "Profesor: "+getNombre()+" | "+getId()+" | "+departamento;}
}
