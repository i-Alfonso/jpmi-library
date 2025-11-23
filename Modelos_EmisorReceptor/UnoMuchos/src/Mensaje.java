
public class Mensaje {
    String id;
    int dato;
    
    public Mensaje(String id, int dato)
      {
       this.id=id;
       this.dato=dato;
      }
   
    @Override
    public String toString()
    {
     return "MENSAJE: ("+id+","+dato+")";  
    }
}
