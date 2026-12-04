package modelo;
public class Facultad {
 private final String nombre;
 public Facultad(String n){if(n==null||n.isBlank())throw new IllegalArgumentException("Nombre requerido");nombre=n.trim();}
 public String getNombre(){return nombre;} public String toString(){return nombre;}
}
