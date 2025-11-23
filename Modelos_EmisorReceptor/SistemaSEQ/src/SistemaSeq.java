
import Jpmi.*;

public class SistemaSeq {
    public static void main(String args[])
      {
       CanalSimple canal=new CanalSimple();
       
       Emisor emisor=new Emisor(100,canal);
       Receptor receptor=new Receptor(canal);
       
       Secuencial seq=new Secuencial(new Proceso[]{receptor,emisor});
       seq.run();
      }
}
