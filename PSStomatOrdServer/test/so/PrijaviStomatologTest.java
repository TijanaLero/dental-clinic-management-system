package so;

import model.Pacijent;
import model.Stomatolog;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Testira validaciju parametara (precondition) za prijavu stomatologa na
 * sistem, bez povezivanja na bazu podataka (execute() se namerno ne poziva
 * jer bi zahtevao aktivnu konekciju - testira se samo poslovno pravilo
 * validacije).
 *
 * @author Lero
 */
public class PrijaviStomatologTest {

    private final PrijaviStomatolog so = new PrijaviStomatolog();

    @Test(expected = Exception.class)
    public void nullParametarSeOdbija() throws Exception {
        so.precondition(null);
    }

    @Test(expected = Exception.class)
    public void pogresanTipParametraSeOdbija() throws Exception {
        so.precondition(new Pacijent());
    }

    @Test
    public void validanStomatologProlazi() throws Exception {
        Stomatolog s = new Stomatolog();
        s.setUsername("marijas");
        s.setPassword("marija123");
        so.precondition(s);
        // ako nije bačen izuzetak, validacija je prošla - test prolazi
    }
}
