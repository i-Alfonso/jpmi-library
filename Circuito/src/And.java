
import Jpmi.*;

public class And implements Proceso {

    CanalSimple canalIn1, canalIn2, canalOut;
    Integer valorBool1, valorBool2, valorBool3;

    public And(CanalSimple canalIn1, CanalSimple canalIn2, CanalSimple canalOut) {
        this.canalIn1 = canalIn1;
        this.canalIn2 = canalIn2;
        this.canalOut = canalOut;
        valorBool1 = null;
        valorBool2 = null;
        valorBool3 = null;
    }

    public void run() {

        Lee lee1 = new Lee(canalIn1);
        Lee lee2 = new Lee(canalIn2);

        Paralelo par = new Paralelo(new Proceso[]{
            lee1,
            lee2
        });
        par.run();
        valorBool1 = (Integer) lee1.getDato();
        valorBool2 = (Integer) lee2.getDato();
        if ((valorBool1 == 1) && (valorBool2 == 1)) {
            valorBool3 = 1;
        } else {
            valorBool3 = 0;
        }
        canalOut.send(valorBool3);
    }
}
