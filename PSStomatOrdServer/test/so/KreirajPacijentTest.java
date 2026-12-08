package so;

import model.Pacijent;
import model.Stomatolog;
import org.junit.Test;

/**
 * Testira validaciju parametara pri kreiranju pacijenta.
 *
 * @author Lero
 */
public class KreirajPacijentTest {

    private final KreirajPacijent so = new KreirajPacijent();

    @Test(expected = Exception.class)
    public void nullParametarSeOdbija() throws Exception {
        so.precondition(null);
    }

    @Test(expected = Exception.class)
    public void pogresanTipParametraSeOdbija() throws Exception {
        so.precondition(new Stomatolog());
    }

    @Test
    public void validanPacijentProlazi() throws Exception {
        Pacijent p = new Pacijent();
        p.setIme("Marko");
        p.setPrezime("Jevtić");
        so.precondition(p);
    }
}
