import Jpmi.*;

public class UnoMuchosV2 {
    public static void main(String args[])
      {
       CanalSimple c1=new CanalSimple();
       CanalSimple c2=new CanalSimple();
       CanalSimple c3=new CanalSimple();
       
       
       
       Alternativa alt=new Alternativa(new Guarda[]{
           new Guarda(true,new Receptor("R1",c1)),
           new Guarda(true,new Receptor("R2",c2)),
           new Guarda(true,new Receptor("R3",c3)),
       });
       
       Emisor emisor=new Emisor(new Mensaje("MSG",100),alt,c1,c2,c3);
       
       Paralelo par=new Paralelo(new Proceso[]{
                                             emisor,
                                             alt
                                            });
       
       par.run();
       //System.exit(0);
      }
}

