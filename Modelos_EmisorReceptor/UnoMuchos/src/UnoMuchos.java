
import Jpmi.*;

public class UnoMuchos {
    public static void main(String args[])
      {
       CanalSimple c1=new CanalSimple();
       CanalSimple c2=new CanalSimple();
       CanalSimple c3=new CanalSimple();
       
       Paralelo par=new Paralelo(new Proceso[]{
                   new Emisor(new Mensaje("MSG",100),c1,c2,c3),
                   new Receptor("R3",c3),
                   new Receptor("R2",c2),
                   new Receptor("R1",c1)
                   
                   
       });
       
       par.run();
       System.exit(0);
      }
}
