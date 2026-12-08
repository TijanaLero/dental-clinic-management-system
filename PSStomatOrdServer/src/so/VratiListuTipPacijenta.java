/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import java.util.ArrayList;
import model.TipPacijenta;

/**
 *
 * @author Lero
 */
public class VratiListuTipPacijenta extends OpstaSO<ArrayList<TipPacijenta>> {

    @Override
    protected void precondition(Object param) throws Exception {
         if(param == null || !(param instanceof TipPacijenta)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<TipPacijenta> executeOperation(Object param) throws Exception {
        ArrayList<TipPacijenta> tp = dbr.vratiListuSlogovaKriterijum((TipPacijenta)param);
        return tp;
    }
}
