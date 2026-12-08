package validation;

import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Testira Validator - fluent klasu za validaciju unosa na klijentskoj
 * strani (koristi se u svim formama pre slanja zahteva na server). Čista
 * logika, bez ijedne spoljne zavisnosti, pa je pogodna za unit testiranje.
 *
 * @author Lero
 */
public class ValidatorTest {

    @Test
    public void notNullOrEmptyProlaziZaNepraznuVrednost() throws ValidationException {
        Validator.startValidation()
                 .validateNotNullOrEmpty("Marko", "Greška")
                 .throwIfInvalide();
    }

    @Test(expected = ValidationException.class)
    public void notNullOrEmptyBacaIzuzetakZaNull() throws ValidationException {
        Validator.startValidation()
                 .validateNotNullOrEmpty(null, "Polje je obavezno!")
                 .throwIfInvalide();
    }

    @Test(expected = ValidationException.class)
    public void notNullOrEmptyBacaIzuzetakZaPrazanString() throws ValidationException {
        Validator.startValidation()
                 .validateNotNullOrEmpty("   ", "Polje je obavezno!")
                 .throwIfInvalide();
    }

    @Test
    public void valueIsIntegerProlaziZaPozitivanBroj() throws ValidationException {
        Validator.startValidation()
                 .validateValueIsInteger("5", "Greška")
                 .throwIfInvalide();
    }

    @Test(expected = ValidationException.class)
    public void valueIsIntegerBacaIzuzetakZaNulu() throws ValidationException {
        Validator.startValidation()
                 .validateValueIsInteger("0", "Greška")
                 .throwIfInvalide();
    }

    @Test(expected = ValidationException.class)
    public void valueIsIntegerBacaIzuzetakZaNegativanBroj() throws ValidationException {
        Validator.startValidation()
                 .validateValueIsInteger("-3", "Greška")
                 .throwIfInvalide();
    }

    @Test(expected = ValidationException.class)
    public void valueIsIntegerBacaIzuzetakZaTekst() throws ValidationException {
        Validator.startValidation()
                 .validateValueIsInteger("abc", "ID mora biti broj!")
                 .throwIfInvalide();
    }

    @Test
    public void valueIsDoubleProlaziZaPozitivnuVrednost() throws ValidationException {
        Validator.startValidation()
                 .validateValueIsDouble("1500.50", "Greška")
                 .throwIfInvalide();
    }

    @Test(expected = ValidationException.class)
    public void valueIsDoubleBacaIzuzetakZaNulu() throws ValidationException {
        Validator.startValidation()
                 .validateValueIsDouble("0", "Greška")
                 .throwIfInvalide();
    }

    @Test(expected = ValidationException.class)
    public void valueIsDoubleBacaIzuzetakZaNegativnuVrednost() throws ValidationException {
        Validator.startValidation()
                 .validateValueIsDouble("-100", "Greška")
                 .throwIfInvalide();
    }

    @Test
    public void valueIsDateProlaziZaIspravanFormat() throws ValidationException {
        Validator.startValidation()
                 .validateValueIsDate("07-10-2025", "dd-MM-yyyy", "Datum nije validan!")
                 .throwIfInvalide();
    }

    @Test(expected = ValidationException.class)
    public void valueIsDateBacaIzuzetakZaPogresanFormat() throws ValidationException {
        Validator.startValidation()
                 .validateValueIsDate("nije-datum", "dd-MM-yyyy", "Datum nije validan!")
                 .throwIfInvalide();
    }

    @Test(expected = ValidationException.class)
    public void listIsNotEmptyBacaIzuzetakZaNull() throws ValidationException {
        Validator.startValidation()
                 .validateListIsNotEmpty(null, "Lista ne sme biti prazna!")
                 .throwIfInvalide();
    }

    @Test(expected = ValidationException.class)
    public void listIsNotEmptyBacaIzuzetakZaPraznuListu() throws ValidationException {
        Validator.startValidation()
                 .validateListIsNotEmpty(new ArrayList<>(), "Lista ne sme biti prazna!")
                 .throwIfInvalide();
    }

    @Test
    public void listIsNotEmptyProlaziZaNepraznuListu() throws ValidationException {
        List<String> lista = new ArrayList<>();
        lista.add("stavka");
        Validator.startValidation()
                 .validateListIsNotEmpty(lista, "Greška")
                 .throwIfInvalide();
    }

    @Test
    public void ulancaneValidacijeAkumulirajuSveGreske() {
        try {
            Validator.startValidation()
                     .validateNotNullOrEmpty(null, "Ime je obavezno!")
                     .validateValueIsInteger("abc", "ID mora biti broj!")
                     .throwIfInvalide();
            fail("Očekivan je ValidationException, ali nije bačen.");
        } catch (ValidationException ex) {
            assertTrue(ex.getMessage().contains("Ime je obavezno!"));
            assertTrue(ex.getMessage().contains("ID mora biti broj!"));
        }
    }
}
