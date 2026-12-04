package modelo;
public abstract class Persona {
 private final String nombre,id,email;
 protected Persona(String nombre,String id,String email){if(nombre==null||nombre.isBlank()||id==null||id.isBlank()||email==null||!email.contains("@"))throw new IllegalArgumentException("Datos personales invalidos");this.nombre=nombre.trim();this.id=id.trim();this.email=email.trim();}
 public String getNombre(){return nombre;} public String getId(){return id;} public String getEmail(){return email;}
 public abstract String mostrarInformacion();
}
