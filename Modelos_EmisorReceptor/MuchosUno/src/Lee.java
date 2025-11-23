
import Jpmi.*;

public class Lee implements Proceso{
    CanalSimple canalIn;
    Mensaje msg;
    
    public Lee(CanalSimple canalIn){
        this.canalIn=canalIn;
        msg=null;
    }
    
    public Mensaje getMsg(){
        return msg;
    }
    
    @Override
    public void run(){
        msg=(Mensaje)canalIn.receive();
        System.out.println(msg);
    }
}
