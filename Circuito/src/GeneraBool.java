
import Jpmi.*;

public class GeneraBool implements Proceso {
    Integer bool1, bool2, bool3;
    CanalSimple canalOut1, canalOut2, canalOut3;
    
    public GeneraBool(Integer bool1, Integer bool2, Integer bool3, CanalSimple canalOut1, CanalSimple canalOut2, CanalSimple canalOut3){
        this.bool1=bool1;
        this.bool2=bool2;
        this.bool3=bool3;
        this.canalOut1=canalOut1;
        this.canalOut2=canalOut2;
        this.canalOut3=canalOut3;
    }
    
    @Override
    public void run(){
        Paralelo par=new Paralelo(new Proceso[]{
            new Escribe(bool1,canalOut1),
            new Escribe(bool2,canalOut2),
            new Escribe(bool3,canalOut3)
        });
        par.run();
    }
}
