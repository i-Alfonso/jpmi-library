import Jpmi.*;
public class Receptor implements Proceso {
    CanalSimple canalIn;
    Integer msg;
    
    public Receptor(CanalSimple canalIn)
      {
       this.canalIn=canalIn;
       this.msg=null;
      }
    
    @Override
    public void run()
      {
       msg=(Integer)canalIn.receive();
       System.out.println("Proceso Receptor recibiendo el mensaje "+msg+" del Emisor");
       System.out.println("Proceso RECEPTOR termina su ejecucion");
      }
}
