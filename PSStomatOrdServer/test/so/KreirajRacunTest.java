package so;

import model.Pacijent;
import model.Racun;
import org.junit.Test;

/**
 * Testira validaciju parametara pri kreiranju računa.
 *
 * @author Lero
 */
public class KreirajRacunTest {

    private final KreirajRacun so = new KreirajRacun();

    @Test(expected = Exception.class)
    public void nullParametarSeOdbija() throws Exception {
        so.precondition(null);
    }

    @Test(expected = Exception.class)
    public void pogresanTipParametraSeOdbija() throws Exception {
        so.precondition(new Pacijent());
    }

    @Test
    public void validanRacunProlazi() throws Exception {
        so.precondition(new Racun());
    }
}
