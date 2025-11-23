import Jpmi.*;
public class Emisor implements Proceso {
    CanalSimple canal[];
    Integer msg;
    
    public Emisor(Integer msg, CanalSimple...canal)
       {
        this.canal=canal;
        this.msg=msg;
       }
    
    @Override
    public void run()
      {
       System.out.println("Proceso Emisor enviando el valor "+msg+" al receptor...");
       
       for(int i=0; i<canal.length;i++)
             canal[i].send(msg);
       System.out.println("Proceso Emisor Termina su ejecucion...");
      }
}
