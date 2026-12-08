/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import java.util.ArrayList;
import model.Racun;
import model.StavkaRacuna;
import model.VrstaUsluge;


/**
 *
 * @author Lero
 */
public class PromeniRacun extends OpstaSO<Void>{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Racun)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected Void executeOperation(Object param) throws Exception {
        Racun r = (Racun) param;
        StavkaRacuna sr = new StavkaRacuna(r, new VrstaUsluge());
        ArrayList<StavkaRacuna> stareStavke = dbr.vratiListuSlogovaKriterijum1(sr);
        for (StavkaRacuna stavkaRacuna : stareStavke) {
            stavkaRacuna.setRacun(r);
        }
        System.out.println("ucitane stare stavke");
        ArrayList<StavkaRacuna> noveStavke = r.getStavke();
        for (StavkaRacuna stavkaRacuna : noveStavke) {
            stavkaRacuna.setRacun(r);
        }
        System.out.println("ovdje krecu for petlje");
        for (StavkaRacuna stara : stareStavke) {
            boolean postojiUNovim = false;
            for (StavkaRacuna nova : noveStavke) {
                if (stara.getRacun().getIdRacun() == nova.getRacun().getIdRacun() &&
                    stara.getRb()== nova.getRb()) {
                    postojiUNovim = true;
                    dbr.brisiSlog(stara);
                    dbr.pamtiSlog(nova); 
                    break;
                }
            }
            if (!postojiUNovim) {
                dbr.brisiSlog(stara);
            }  
        }
        
        for (StavkaRacuna nova : noveStavke) {
            boolean postojiUStarim = false;
            for (StavkaRacuna stara : stareStavke) {
                if (stara.getRacun().getIdRacun() == nova.getRacun().getIdRacun() &&
                    stara.getRb()== nova.getRb()) {
                    postojiUStarim = true;
                    break;
                }
            }
            if (!postojiUStarim) {
                dbr.pamtiSlog(nova);
            }
        }
        
        dbr.promeniSlog(r);
        return null;
    }
}
