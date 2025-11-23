
import Jpmi.*;

public class Circuito {
    public static void main(String[] args) {
       CanalSimple a=new CanalSimple();
       CanalSimple b=new CanalSimple();
       CanalSimple c=new CanalSimple();
       CanalSimple d=new CanalSimple();
       CanalSimple e=new CanalSimple();
       CanalSimple f=new CanalSimple();
       CanalSimple g=new CanalSimple();
       CanalSimple x1=new CanalSimple();
       CanalSimple x2=new CanalSimple();
       CanalSimple x3=new CanalSimple();
       CanalSimple y1=new CanalSimple();
       CanalSimple y2=new CanalSimple();
       CanalSimple z1=new CanalSimple();
       CanalSimple z2=new CanalSimple();
       
       Paralelo par=new Paralelo(new Proceso[]{
               new GeneraBool(1,1,1,a,b,c),
               new Delta(a,x1,x2,x3),
               new Delta(b,y1,y2),
               new Delta(c,z1,z2),
               new Not(x2,d),
               new And(d,y2,e),
               new And(x3,z2,f),
               new Or(e,f,g),
               new Conversor(x1,y1,z1,g)   
       });
       par.run();
    }
}
