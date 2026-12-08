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
public class VratiListuStomatolog extends OpstaSO<ArrayList<Stomatolog>> {

    @Override
    protected void precondition(Object param) throws Exception {
         if(param == null || !(param instanceof Stomatolog)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<Stomatolog> executeOperation(Object param) throws Exception {
        ArrayList<Stomatolog> s = dbr.vratiListuSlogovaKriterijum((Stomatolog)param);
        return s;
    }
}
