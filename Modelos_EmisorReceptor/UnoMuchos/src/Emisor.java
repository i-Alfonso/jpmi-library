
import Jpmi.*;

public class Emisor implements Proceso{
    CanalSimple canal[];
    Mensaje msg;
    Alternativa alt;
    
    public Emisor(Mensaje msg,Alternativa alt,CanalSimple...canal)
      {
       this.canal=canal;
       this.alt=alt;
       this.msg=msg;
      }
   
    @Override
    public void run()
      {
       int indice=0;
       indice=alt.select();
       System.out.println("INDICE===>"+indice);
       if(indice==-1)
           System.exit(0);
       else{
           System.out.println("EMISOR enviando "+msg+" al receptor "+(indice+1)+"...");
           canal[indice].send(msg);
       }
          
       
       
      /*
       Alternativa alt=new Alternativa(new Guarda[]{
           new Guarda(true,new Escribe("EMISOR enviando "+msg+" al receptor 1...",msg,canal[0])),
           new Guarda(false,new Escribe("EMISOR enviando "+msg+" al receptor 2...",msg,canal[1])),
           new Guarda(true,new Escribe("EMISOR enviando "+msg+" al receptor 3...",msg,canal[2]))
           
       });
      */
          
      // alt.run();
       
      }
}
