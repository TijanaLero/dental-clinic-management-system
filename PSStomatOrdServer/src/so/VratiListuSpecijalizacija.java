/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import java.util.ArrayList;
import model.Specijalizacija;

/**
 *
 * @author Lero
 */
public class VratiListuSpecijalizacija extends OpstaSO<ArrayList<Specijalizacija>> {

    @Override
    protected void precondition(Object param) throws Exception {
         if(param == null || !(param instanceof Specijalizacija)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<Specijalizacija> executeOperation(Object param) throws Exception {
        ArrayList<Specijalizacija> s = dbr.vratiListuSlogovaKriterijum((Specijalizacija)param);
        return s;
    }
}
