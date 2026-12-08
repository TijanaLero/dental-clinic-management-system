package so;

import model.Pacijent;
import model.Racun;
import org.junit.Test;

/**
 * Testira validaciju parametara operacije za pretragu/listanje računa
 * (koristi se i za "svi računi" i za "neki računi po kriterijumu", pošto
 * oba slučaja u Controller-u dele istu VratiListuRacun sistemsku
 * operaciju - vidi Controller.vratiListuSviRacun / vratiListuNekiRacun).
 *
 * @author Lero
 */
public class VratiListuRacunTest {

    private final VratiListuRacun so = new VratiListuRacun();

    @Test(expected = Exception.class)
    public void nullParametarSeOdbija() throws Exception {
        so.precondition(null);
    }

    @Test(expected = Exception.class)
    public void pogresanTipParametraSeOdbija() throws Exception {
        so.precondition(new Pacijent());
    }

    @Test
    public void prazanRacunProlazi() throws Exception {
        so.precondition(new Racun());
    }

    @Test
    public void racunSaKriterijumomProlazi() throws Exception {
        Racun r = new Racun();
        r.setIdRacun(5);
        so.precondition(r);
    }
}
