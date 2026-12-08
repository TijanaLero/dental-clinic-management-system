package so;

import org.junit.Test;

/**
 * Testira validaciju parametara nove dashboard operacije za top pacijente
 * po broju izvršenih usluga.
 *
 * @author Lero
 */
public class VratiTopPacijenteTest {

    private final VratiTopPacijente so = new VratiTopPacijente();

    @Test
    public void nullParametarJeDozvoljen() throws Exception {
        so.precondition(null);
    }

    @Test
    public void pozitivanBrojProlazi() throws Exception {
        so.precondition(5);
    }

    @Test(expected = Exception.class)
    public void nulaSeOdbija() throws Exception {
        so.precondition(0);
    }

    @Test(expected = Exception.class)
    public void negativanBrojSeOdbija() throws Exception {
        so.precondition(-3);
    }

    @Test(expected = Exception.class)
    public void pogresanTipParametraSeOdbija() throws Exception {
        so.precondition("5");
    }
}
