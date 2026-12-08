/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import java.util.ArrayList;
import model.Pacijent;

/**
 *
 * @author Lero
 */
public class VratiListuSviPacijenti extends OpstaSO<ArrayList<Pacijent>> {

    @Override
    protected void precondition(Object param) throws Exception {
         if(param == null || !(param instanceof Pacijent)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<Pacijent> executeOperation(Object param) throws Exception {
        return dbr.vratiListuSvihSlogova((Pacijent)param);
    }
}
