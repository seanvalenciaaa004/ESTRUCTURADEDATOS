package servicios;
import java.io.*;import java.nio.file.*;import java.util.*;import estructuras.Cola;import excepciones.ArchivoInvalidoException;
public class ProcesadorCSV{
 public record Resultado(int exitosas,List<String>fallidas){}
 public Resultado procesar(Path archivo,SistemaAcademico sistema)throws ArchivoInvalidoException{if(!Files.isRegularFile(archivo))throw new ArchivoInvalidoException("Archivo no encontrado: "+archivo);Cola<String[]>q=new Cola<>();try(BufferedReader r=Files.newBufferedReader(archivo)){String l;int n=0;while((l=r.readLine())!=null){n++;if(l.isBlank())continue;String[]p=l.split(",",-1);if(p.length!=2)throw new ArchivoInvalidoException("CSV invalido en linea "+n);q.encolar(new String[]{p[0].trim(),p[1].trim()});}}catch(IOException e){throw new ArchivoInvalidoException("Error leyendo CSV: "+e.getMessage());}int ok=0;List<String>bad=new ArrayList<>();while(!q.estaVacia()){String[]s=q.desencolar();try{sistema.inscribir(s[0],s[1]);ok++;}catch(Exception e){bad.add(s[0]+" -> "+s[1]+": "+e.getMessage());}}return new Resultado(ok,List.copyOf(bad));}
}
