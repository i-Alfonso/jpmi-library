import Jpmi.*;

public class GeneraNaturales {
    public static void main(String args[]){
        CanalSimple canal1=new CanalSimple();
        CanalSimple canal2=new CanalSimple();
        CanalSimple canal3=new CanalSimple();
        CanalSimple canal4=new CanalSimple();
        
        Paralelo par=new Paralelo(new Proceso[]{
           new Prefijo(0,canal4,canal1),
           new Delta(canal1,canal2,canal3),
           new Display(101,canal2),
           new Suc(canal3,canal4)
        });
        
        par.run();
        
        
        
    }
    
    
    
    
}
