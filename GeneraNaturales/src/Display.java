
import Jpmi.*;

public class Display implements Proceso {
    CanalSimple canalIn;
    Integer numero;
    int limite;
    
    public Display(int limite, CanalSimple canalIn) {
        this.limite = limite;
        this.canalIn = canalIn;
        numero = null;
    }
    
    public void run() {
        for (int i = 1; i <= limite; i++) {
            numero = (Integer) canalIn.receive();
            System.out.println(numero);
        }
        System.exit(0);
    }
    
}
