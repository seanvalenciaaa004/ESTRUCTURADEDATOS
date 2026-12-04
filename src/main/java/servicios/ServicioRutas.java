package servicios;
import java.util.*;
/** Grafo no dirigido con matriz nativa de adyacencia y algoritmo de Dijkstra. */
public class ServicioRutas{
 private final List<String> edificios=new ArrayList<>();private int[][] distancias=new int[0][0];
 public void agregarEdificio(String n){if(n==null||n.isBlank()||edificios.contains(n))throw new IllegalArgumentException("Edificio invalido o repetido");edificios.add(n.trim());int z=edificios.size();int[][]m=new int[z][z];for(int i=0;i<z-1;i++)System.arraycopy(distancias[i],0,m[i],0,z-1);distancias=m;}
 private int indice(String n){int i=edificios.indexOf(n);if(i<0)throw new IllegalArgumentException("Edificio no encontrado: "+n);return i;}
 public void conectar(String a,String b,int metros){if(metros<=0)throw new IllegalArgumentException("La distancia debe ser positiva");int i=indice(a),j=indice(b);if(i==j)throw new IllegalArgumentException("No se permite conectar un edificio consigo mismo");distancias[i][j]=distancias[j][i]=metros;}
 public List<String> getEdificios(){return List.copyOf(edificios);}
 public int getDistancia(String a,String b){return distancias[indice(a)][indice(b)];}
 public String rutaMasCorta(String a,String b){
  int n=edificios.size(),o=indice(a),d=indice(b);int[]dist=new int[n],prev=new int[n];boolean[]vis=new boolean[n];Arrays.fill(dist,Integer.MAX_VALUE);Arrays.fill(prev,-1);dist[o]=0;
  for(int k=0;k<n;k++){int u=-1;for(int i=0;i<n;i++)if(!vis[i]&&(u<0||dist[i]<dist[u]))u=i;if(u<0||dist[u]==Integer.MAX_VALUE)break;vis[u]=true;for(int v=0;v<n;v++)if(distancias[u][v]>0&&!vis[v]&&dist[u]<=Integer.MAX_VALUE-distancias[u][v]&&dist[u]+distancias[u][v]<dist[v]){dist[v]=dist[u]+distancias[u][v];prev[v]=u;}}
  if(dist[d]==Integer.MAX_VALUE)return "No existe ruta entre "+a+" y "+b;List<String>camino=new ArrayList<>();for(int x=d;x!=-1;x=prev[x])camino.add(edificios.get(x));Collections.reverse(camino);return String.join(" -> ",camino)+" | Distancia total: "+dist[d]+" metros";
 }
}