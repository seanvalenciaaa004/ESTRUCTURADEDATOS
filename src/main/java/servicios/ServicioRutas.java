package servicios;
import java.util.*;
public class ServicioRutas{
 private final List<String> edificios=new ArrayList<>();private int[][] distancias=new int[0][0];
 public void agregarEdificio(String n){if(n==null||n.isBlank()||edificios.contains(n))throw new IllegalArgumentException("Edificio invalido o repetido");edificios.add(n);int z=edificios.size();int[][]m=new int[z][z];for(int i=0;i<z-1;i++)System.arraycopy(distancias[i],0,m[i],0,z-1);distancias=m;}
 private int indice(String n){int i=edificios.indexOf(n);if(i<0)throw new IllegalArgumentException("Edificio no encontrado: "+n);return i;}
 public void conectar(String a,String b,int metros){if(metros<=0)throw new IllegalArgumentException("Distancia debe ser positiva");int i=indice(a),j=indice(b);distancias[i][j]=distancias[j][i]=metros;}
 public String rutaMasCorta(String a,String b){int n=edificios.size(),o=indice(a),d=indice(b);int[]v=new int[n],p=new int[n];boolean[]vis=new boolean[n];Arrays.fill(v,Integer.MAX_VALUE);Arrays.fill(p,-1);v[o]=0;for(int k=0;k<n;k++){int u=-1;for(int i=0;i<n;i++)if(!vis[i]&&(u<0||v[i]<v[u]))u=i;if(u<0||v[u]==Integer.MAX_VALUE)break;vis[u]=true;for(int j=0;j<n;j++)if(distancias[u][j]>0&&!vis[j]&&v[u]+distancias[u][j]<v[j]){v[j]=v[u]+distancias[u][j];p[j]=u;}}if(v[d]==Integer.MAX_VALUE)return "No existe ruta";List<String>c=new ArrayList<>();for(int x=d;x!=-1;x=p[x])c.add(edificios.get(x));Collections.reverse(c);return String.join(" -> ",c)+" | Distancia total: "+v[d]+" metros";}
}
