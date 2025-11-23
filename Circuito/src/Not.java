
import Jpmi.*;

public class Not implements Proceso{
    CanalSimple canalIn, canalOut;
    Integer valorBool1, valorBool2;
    
    public Not(CanalSimple canalIn, CanalSimple canalOut){
        this.canalIn=canalIn;
        this.canalOut=canalOut;
        valorBool1=null;
        valorBool2=null;
    }
    
    @Override
    public void run(){
         valorBool1=(Integer)canalIn.receive();
         if(valorBool1==1)
             valorBool2=0;
         else valorBool2=1;
         canalOut.send(valorBool2);
    }
}
