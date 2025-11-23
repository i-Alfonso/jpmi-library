
import Jpmi.*;

public class Prefijo implements Proceso {
    CanalSimple canalIn, canalOut;
    Integer num;
    
    public Prefijo(Integer num,CanalSimple canalIn, CanalSimple canalOut){
        this.canalIn = canalIn;
        this.canalOut = canalOut;
        this.num = num;
    }
    
    public void run(){
        canalOut.send(num);
        Id id=new Id(canalIn,canalOut);
        id.run();
    }
}
