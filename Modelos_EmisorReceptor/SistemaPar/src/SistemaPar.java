import Jpmi.*;

public class SistemaPar {
    public static void main(String args[])
      {
       CanalSimple canal=new CanalSimple();
        
       Proceso seq=new Paralelo(new Proceso[]{
                                new Emisor(100,canal), 
                                new Receptor(canal)
                                });
       seq.run();
       
      }
}
