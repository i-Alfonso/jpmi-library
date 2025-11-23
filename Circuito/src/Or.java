import Jpmi.*;

public class Or implements Proceso {

    CanalSimple canalIn1, canalIn2, canalOut;
    Integer valorBool1, valorBool2, valorBool3;

    public Or(CanalSimple canalIn1, CanalSimple canalIn2, CanalSimple canalOut) {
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
        if ((valorBool1 == 0) && (valorBool2 == 0)) {
            valorBool3 = 0;
        } else {
            valorBool3 = 1;
        }
        canalOut.send(valorBool3);
    }
}
