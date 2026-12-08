/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import model.Racun;
import model.StavkaRacuna;

/**
 *
 * @author Lero
 */
public class KreirajRacun extends OpstaSO<Void>{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Racun)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected Void executeOperation(Object param) throws Exception {
        Racun r = (Racun) param;
        dbr.pamtiSlog(r);
        for(StavkaRacuna s: r.getStavke()){
            s.setRacun(r);
            dbr.pamtiSlog(s);
        }
        return null;
    }
    
}
