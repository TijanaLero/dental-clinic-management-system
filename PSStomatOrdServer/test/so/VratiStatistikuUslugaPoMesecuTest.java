package so;

import model.Racun;
import org.junit.Test;

/**
 * Testira validaciju parametara nove dashboard operacije za statistiku
 * usluga po mesecu. Operacija ne zahteva parametar (period se računa
 * interno u odnosu na trenutni datum na serveru), pa precondition treba
 * da prihvati bilo šta, uključujući null.
 *
 * @author Lero
 */
public class VratiStatistikuUslugaPoMesecuTest {

    private final VratiStatistikuUslugaPoMesecu so = new VratiStatistikuUslugaPoMesecu();

    @Test
    public void nullParametarJeDozvoljen() throws Exception {
        so.precondition(null);
    }

    @Test
    public void biloKojiParametarJeDozvoljen() throws Exception {
        so.precondition(new Racun());
    }
}
