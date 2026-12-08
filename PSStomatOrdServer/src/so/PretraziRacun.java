/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import model.Racun;

/**
 *
 * @author Lero
 */
public class PretraziRacun extends OpstaSO<Racun>{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Racun)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected Racun executeOperation(Object param) throws Exception {    
        return (Racun) dbr.vratiSlog((Racun)param);
    }
}
