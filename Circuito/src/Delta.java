
import Jpmi.*;

public class Delta implements Proceso {
    CanalSimple canalIn, canalOut[];
    Object dato;
    
    public Delta(CanalSimple canalIn, CanalSimple... canalOut){
        this.canalIn=canalIn;
        this.canalOut=canalOut;
        dato=null;
    }
   
    public void run(){
        dato=canalIn.receive();
        
        Escribe escribe[]=new Escribe[canalOut.length];
        for(int i=0;i<escribe.length;i++)
            escribe[i]=new Escribe(dato,canalOut[i]);
        
           Paralelo par=new Paralelo(escribe);
           par.run();
    }
}
