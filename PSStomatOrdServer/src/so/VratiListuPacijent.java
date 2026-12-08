/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import java.util.ArrayList;
import model.Pacijent;
import model.TipPacijenta;

/**
 *
 * @author Lero
 */
public class VratiListuPacijent extends OpstaSO<ArrayList<Pacijent>> {

    @Override
    protected void precondition(Object param) throws Exception {
         if(param == null || !(param instanceof Pacijent)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected ArrayList<Pacijent> executeOperation(Object param) throws Exception {
        ArrayList<TipPacijenta> tipovi = (new VratiListuTipPacijenta()).execute(new TipPacijenta());
        ArrayList<Pacijent> pacijenti = dbr.vratiListuSlogovaKriterijum((Pacijent)param);
        for(Pacijent p: pacijenti){
             for(TipPacijenta tip: tipovi){
                 if(p.getTipPacijenta().getIdTipPacijenta()== tip.getIdTipPacijenta()){
                     p.setTipPacijenta(tip);
                     break;
                 }
             }
         }
        return pacijenti;
    }
}
