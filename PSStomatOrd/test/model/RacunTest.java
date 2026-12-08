package model;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Testira Racun.vratiUslovZaNadjiSlogove() - metodu koja gradi WHERE
 * klauzu za pretragu računa na osnovu popunjenih kriterijuma. Ovo je čista
 * poslovna logika (string building), bez zavisnosti od baze podataka, pa
 * je idealna za unit testiranje.
 *
 * @author Lero
 */
public class RacunTest {

    private Racun r;

    @Before
    public void setUp() {
        r = new Racun();
    }

    @Test
    public void praznaPretragaVracaSamoOsnovniUslov() {
        String uslov = r.vratiUslovZaNadjiSlogove();
        assertEquals(" WHERE 1=1 ", uslov);
    }

    @Test
    public void idRacunaSeDodajeUUslov() {
        r.setIdRacun(5);
        String uslov = r.vratiUslovZaNadjiSlogove();
        assertTrue(uslov.contains("idRacun = 5"));
    }

    @Test
    public void samoDatumOdGenerisePolusinuOgranicenje() {
        r.setDatumOd(LocalDate.of(2025, 10, 1));
        String uslov = r.vratiUslovZaNadjiSlogove();
        assertTrue(uslov.contains("datumIzdavanja >= '2025-10-01'"));
        assertFalse(uslov.contains("BETWEEN"));
    }

    @Test
    public void samoDatumDoGenerisePolusinuOgranicenje() {
        r.setDatumDo(LocalDate.of(2025, 10, 31));
        String uslov = r.vratiUslovZaNadjiSlogove();
        assertTrue(uslov.contains("datumIzdavanja <= '2025-10-31'"));
        assertFalse(uslov.contains("BETWEEN"));
    }

    @Test
    public void datumOdIDatumDoGenerisuBetweenUslov() {
        r.setDatumOd(LocalDate.of(2025, 10, 1));
        r.setDatumDo(LocalDate.of(2025, 10, 31));
        String uslov = r.vratiUslovZaNadjiSlogove();
        assertTrue(uslov.contains("datumIzdavanja BETWEEN '2025-10-01' AND '2025-10-31'"));
    }

    @Test
    public void bezDatumaNemaUslovaPoDatumu() {
        r.setIdRacun(1);
        String uslov = r.vratiUslovZaNadjiSlogove();
        assertFalse(uslov.contains("datumIzdavanja"));
    }

    @Test
    public void idPacijentaSeDodajeUUslov() {
        Pacijent p = new Pacijent();
        p.setIdPacijent(7);
        r.setPacijent(p);
        String uslov = r.vratiUslovZaNadjiSlogove();
        assertTrue(uslov.contains("p.idPacijent = 7"));
    }

    @Test
    public void imeStomatologaGenerisemoLikeUslov() {
        Stomatolog s = new Stomatolog();
        s.setIme("Marija");
        r.setStomatolog(s);
        String uslov = r.vratiUslovZaNadjiSlogove();
        assertTrue(uslov.contains("s.ime LIKE '%Marija%'"));
    }

    @Test
    public void kombinacijaViseKriterijuma() {
        r.setIdRacun(3);
        r.setDatumOd(LocalDate.of(2025, 9, 1));
        r.setDatumDo(LocalDate.of(2025, 9, 30));
        Pacijent p = new Pacijent();
        p.setIdPacijent(2);
        r.setPacijent(p);

        String uslov = r.vratiUslovZaNadjiSlogove();

        assertTrue(uslov.contains("idRacun = 3"));
        assertTrue(uslov.contains("datumIzdavanja BETWEEN '2025-09-01' AND '2025-09-30'"));
        assertTrue(uslov.contains("p.idPacijent = 2"));
    }

    @Test
    public void uslovZaJedanSlogSadrziId() {
        r.setIdRacun(10);
        assertEquals(" idRacun = 10", r.vratiUslovZaNadjiSlog());
    }

    @Test
    public void metapodaciKlaseSuIspravni() {
        assertEquals("Racun", r.vratiImeKlase());
        assertEquals("r", r.vratiAlijas());
        assertEquals("datumIzdavanja, ukupnaCijena, idStomatolog, idPacijent", r.vratiNaziveAtributa());
    }
}
