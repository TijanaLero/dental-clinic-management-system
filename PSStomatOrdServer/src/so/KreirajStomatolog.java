/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import java.util.ArrayList;
import model.Stomatolog;

/**
 *
 * @author Lero
 */
public class KreirajStomatolog extends OpstaSO<Void>{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Stomatolog)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected Void executeOperation(Object param) throws Exception {
        Stomatolog s = (Stomatolog) param;
        ArrayList<Stomatolog> lista = dbr.vratiListuSvihSlogova((Stomatolog)param);
        for (Stomatolog stomatolog : lista) {
            if(stomatolog.getUsername().equals(s.getUsername())){
                throw new Exception("Korisnik sa datim username-om već postoji u bazi");
            }
        }
        dbr.pamtiSlog((Stomatolog) param);
        return null;
    }
    
}
