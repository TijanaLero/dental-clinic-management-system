/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import model.Pacijent;

/**
 *
 * @author Lero
 */
public class PretraziPacijent extends OpstaSO<Pacijent>{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Pacijent)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected Pacijent executeOperation(Object param) throws Exception {
        return (Pacijent) dbr.vratiSlog((Pacijent)param);
    }
}
