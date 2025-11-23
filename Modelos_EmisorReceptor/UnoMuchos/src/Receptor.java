
import Jpmi.*;

public class Receptor implements Proceso {
    
     CanalSimple canalIn;
     Mensaje msg;
     String id;
     public Receptor(String id,CanalSimple canalIn)
       {
        this.id=id;
        this.canalIn=canalIn; 
        msg=null;
       }
     @Override
     public void run()
       {
        msg= (Mensaje)canalIn.receive();
        System.out.println("RECEPTOR "+id+" recibiendo el mensaje "+msg+" del emisor...");
        System.exit(0);
       }
    }
