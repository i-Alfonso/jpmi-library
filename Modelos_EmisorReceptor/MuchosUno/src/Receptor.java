
import Jpmi.*;

public class Receptor implements Proceso {
    
    String id;
    Mensaje mensaje[];
    CanalSimple canal[];
    
    public Receptor(String id, CanalSimple ...canal){
        this.id=id;
        this.canal=canal;
        mensaje=new Mensaje[canal.length];
        for(int i=0;i<mensaje.length;i++)
            mensaje[i]=null;
    }
    
    @Override
    public void run(){
        
        Lee lee1=new Lee(canal[0]);
        Lee lee2=new Lee(canal[1]);
        Lee lee3=new Lee(canal[2]);
        
        /*Secuencial seq=new Secuencial(new Proceso[]{
                            lee2,
                            lee1,
                            lee3
                            });
        seq.run();*/
        
        /*Paralelo par=new Paralelo(new Proceso[]{
                            lee2,
                            lee1,
                            lee3
                            });
        par.run();*/
        
        Alternativa alt=new Alternativa(new Guarda[]{
                  new Guarda(true,lee1),
                  new Guarda(true,lee2),
                  new Guarda(true,lee3)
        });
        alt.run();
        
        int indice=alt.select();
        
        if(indice==-1)
            System.exit(0);
        else{
             System.out.println("***");
            if(indice==0)
                System.out.println(id+" recibiendo "+lee1.getMsg()+"del emisor "+(indice+1)+"...");
            if(indice==1)
                System.out.println(id+" recibiendo "+lee2.getMsg()+"del emisor "+(indice+1)+"...");
            if(indice==2)
                System.out.println(id+" recibiendo "+lee3.getMsg()+"del emisor "+(indice+1)+"...");
        }
        //System.exit(0);
     /*   mensaje[0]=(Mensaje)lee1.getMsg();
        mensaje[1]=(Mensaje)lee2.getMsg();
        mensaje[2]=(Mensaje)lee3.getMsg();
        
        
        for(int i=0;i<canal.length;i++)
          {
           System.out.println(id+" recibiendo "+mensaje[i]+"del emisor "+(i+1)+"...");
          }*/
    }
}
