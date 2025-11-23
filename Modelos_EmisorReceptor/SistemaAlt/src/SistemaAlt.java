import Jpmi.*;

public class SistemaAlt
{
 public static void main(String args[])
 {
  CanalSimple canal=new CanalSimple();
 
  Proceso alt=new Alternativa(new Guarda[]{
              new Guarda(false,new Emisor(100,canal)),
              new Guarda(false,new Receptor(canal))     
              	});
  
  
  //Alternativa alt=new Alternativa(g);
  
  alt.run(); 	
 }
}
