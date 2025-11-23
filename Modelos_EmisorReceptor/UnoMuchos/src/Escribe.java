
import Jpmi.*;
public class Escribe implements Proceso {
    CanalSimple canalOut;
    Mensaje msg;
    String cad;
    
    public Escribe(String cad,Mensaje msg, CanalSimple canalOut){
        this.cad=cad;
        this.msg=msg;
        this.canalOut=canalOut;
    }
    
    @Override
    public void run(){
        System.out.println(cad);
        canalOut.send(msg);
    }
}
