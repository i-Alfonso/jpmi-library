import Jpmi.*;

public class Emisor implements Proceso {
    
    String id;
    CanalSimple canalOut;
    Mensaje msg;
    
    public Emisor(String id, Mensaje msg, CanalSimple canalOut)
       {
        this.id=id;
        this.msg=msg;
        this.canalOut=canalOut;
       }
    
    @Override
    public void run()
      {
       System.out.println(id+"enviando "+msg+" al receptor...");
       canalOut.send(msg);
       System.exit(0);
      }
}

