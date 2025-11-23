
import Jpmi.*;

public class MuchosUno {
    public static void main(String srgs[])
      {
       CanalSimple c1=new CanalSimple();
       CanalSimple c2=new CanalSimple();
       CanalSimple c3=new CanalSimple();
       
       Paralelo par=new Paralelo(new Proceso[]{
                        new Emisor("Emisor 1",new Mensaje("MSG1",10),c1),
                        new Emisor("Emisor 2",new Mensaje("MSG2",50),c2),
                        new Emisor("Emisor 3",new Mensaje("MSG3",20),c3),
                        new Receptor("Receptor",c1,c2,c3)
                            });
        
        par.run();
       
      }
}
