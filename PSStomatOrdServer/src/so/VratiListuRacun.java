/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import java.util.ArrayList;
import model.Racun;
import model.StavkaRacuna;

/**
 *
 * @author Lero
 */
public class VratiListuRacun extends OpstaSO<ArrayList<Racun>> {

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Racun)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<Racun> executeOperation(Object param) throws Exception {
        ArrayList<Racun> racuni = dbr.vratiListuSlozenihSlogova((Racun)param);

        for(Racun r: racuni){
            StavkaRacuna s = new StavkaRacuna();
            s.setRacun(r);
            r.setStavke(dbr.vratiListuSlozenihSlogova(s));
        }
        
       
        return racuni;
    }
}
