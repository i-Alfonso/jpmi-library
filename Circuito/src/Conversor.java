
import Jpmi.*;

public class Conversor implements Proceso {
    CanalSimple c1,c2,c3,c4;
    Integer bool1,bool2,bool3,bool4;
    double base10;
    
    public Conversor(CanalSimple c1, CanalSimple c2, CanalSimple c3, CanalSimple c4)
       {
        this.c1=c1;
        this.c2=c2;
        this.c3=c3;
        this.c4=c4;
        bool1=bool2=bool3=bool4=null;
       }
   
    @Override
    public void run(){
        Lee l1=new Lee(c1);
        Lee l2=new Lee(c2);
        Lee l3=new Lee(c3);
        Lee l4=new Lee(c4);
        
        Paralelo par=new Paralelo(new Proceso[]{
            l1, l2, l3, l4
        });
        par.run();
        bool1=(Integer)l1.getDato();
        bool2=(Integer)l2.getDato();
        bool3=(Integer)l3.getDato();
        bool4=(Integer)l4.getDato();
        
        base10=bool1*Math.pow(2,3)+bool2*Math.pow(2,2)+bool3*Math.pow(2,1)+bool4*Math.pow(2,0);
        
        
        System.out.println("BINARIO="+bool1+""+bool2+""+bool3+""+bool4+" BASE 10="+base10);
    }
}
