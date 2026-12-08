/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import java.util.ArrayList;
import model.VrstaUsluge;

/**
 *
 * @author Lero
 */
public class VratiListuVrstaUsluge extends OpstaSO<ArrayList<VrstaUsluge>> {

    @Override
    protected void precondition(Object param) throws Exception {
         if(param == null || !(param instanceof VrstaUsluge)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<VrstaUsluge> executeOperation(Object param) throws Exception {
        ArrayList<VrstaUsluge> vu = dbr.vratiListuSlogovaKriterijum((VrstaUsluge)param);
        return vu;
    }
}
