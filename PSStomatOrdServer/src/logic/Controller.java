/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

import java.util.ArrayList;
import model.*;
import so.*;

/**
 *
 * @author Lero
 */
public class Controller {
    private static Controller instance;
    private Stomatolog prijavljeni;

    private Controller() {
    }
    
     public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }
    
   public Stomatolog prijaviStomatolog(Stomatolog stomatolog) throws Exception{
       OpstaSO prijaviStomatolog = new PrijaviStomatolog();
       Stomatolog stomatologP = (Stomatolog) prijaviStomatolog.execute(stomatolog);
       prijavljeni = stomatologP;
       return stomatologP;
   }

    public void kreirajVrstaUsluge(VrstaUsluge vu) throws Exception {
        OpstaSO kreirajVU = new KreirajVrstaUsluge();
        kreirajVU.execute(vu);
    }

    public ArrayList<VrstaUsluge> vratiListuSviVrstaUsluge(VrstaUsluge vu) throws Exception {
        OpstaSO vratiListuSviVrstaUsluge = new VratiListuSviVrstaUsluge();
        return (ArrayList<VrstaUsluge>) vratiListuSviVrstaUsluge.execute(vu);
    }

    public ArrayList<VrstaUsluge> vratiListuNekiVrstaUsluge(VrstaUsluge vu) throws Exception {
        OpstaSO vratiListuNekiVrstaUsluge = new VratiListuVrstaUsluge();
        return (ArrayList<VrstaUsluge>) vratiListuNekiVrstaUsluge.execute(vu);
    }

    public void obrisiVrstaUsluge(VrstaUsluge vu) throws Exception {
        OpstaSO obrisiVrstaUsluge = new ObrisiVrstaUsluge();
        obrisiVrstaUsluge.execute(vu);
    }

    public void promeniVrstaUsluge(VrstaUsluge vu) throws Exception {
        OpstaSO promeniVrstaUsluge = new PromeniVrstaUsluge();
        promeniVrstaUsluge.execute(vu);
    }

    public void kreirajTipPacijenta(TipPacijenta tp) throws Exception {
        OpstaSO kreirajTP = new KreirajTipPacijenta();
        kreirajTP.execute(tp);
    }

    public ArrayList<TipPacijenta> vratiListuSviTipPacijenta(TipPacijenta tp) throws Exception {
        OpstaSO vratiListuSviTipPacijenta = new VratiListuSviTipPacijenta();
        return (ArrayList<TipPacijenta>) vratiListuSviTipPacijenta.execute(tp);
    }

    public ArrayList<TipPacijenta> vratiListuNekiTipPacijenta(TipPacijenta tp) throws Exception {
        OpstaSO vratiListuNekiTipPacijenta = new VratiListuTipPacijenta();
        return (ArrayList<TipPacijenta>) vratiListuNekiTipPacijenta.execute(tp);
    }

    public void obrisiTipPacijenta(TipPacijenta tp) throws Exception {
        OpstaSO obrisiTipPacijenta = new ObrisiTipPacijenta();
        obrisiTipPacijenta.execute(tp);
    }

    public void promeniTipPacijenta(TipPacijenta tp) throws Exception {
        OpstaSO promeniTipPacijenta = new PromeniTipPacijenta();
        promeniTipPacijenta.execute(tp);
    }

    public void kreirajStomatolog(Stomatolog s) throws Exception {
        OpstaSO kreirajS = new KreirajStomatolog();
        kreirajS.execute(s);
    }

    public ArrayList<Stomatolog> vratiListuSviStomatolog(Stomatolog s) throws Exception {
        OpstaSO vratiListuSviStomatolog = new VratiListuSviStomatolog();
        return (ArrayList<Stomatolog>) vratiListuSviStomatolog.execute(s);
    }

    public ArrayList<Stomatolog> vratiListuNekiStomatolog(Stomatolog s) throws Exception {
        OpstaSO vratiListuNekiStomatolog = new VratiListuStomatolog();
        return (ArrayList<Stomatolog>) vratiListuNekiStomatolog.execute(s);
    }

    public void obrisiStomatolog(Stomatolog s) throws Exception {
        OpstaSO obrisiStomatolog = new ObrisiStomatolog();
        obrisiStomatolog.execute(s);
    }

    public void promeniStomatolog(Stomatolog s) throws Exception {
        OpstaSO promeniStomatolog = new PromeniStomatolog();
        promeniStomatolog.execute(s);
    }

    public void kreirajSpecijalizacija(Specijalizacija s) throws Exception {
        OpstaSO kreirajS = new UbaciSpecijalizacija();
        kreirajS.execute(s);
    }

    public ArrayList<Specijalizacija> vratiListuSviSpecijalizacija(Specijalizacija s) throws Exception {
        OpstaSO vratiListuSviSpecijalizacija = new VratiListuSviSpecijalizacija();
        return (ArrayList<Specijalizacija>) vratiListuSviSpecijalizacija.execute(s);
    }

    public ArrayList<Specijalizacija> vratiListuNekiSpecijalizacija(Specijalizacija s) throws Exception {
        OpstaSO vratiListuNekiSpecijalizacija = new VratiListuSpecijalizacija();
        return (ArrayList<Specijalizacija>) vratiListuNekiSpecijalizacija.execute(s);
    }

    public void obrisiSpecijalizacija(Specijalizacija s) throws Exception {
        OpstaSO obrisiSpecijalizacija = new ObrisiSpecijalizacija();
        obrisiSpecijalizacija.execute(s);
    }

    public void promeniSpecijalizacija(Specijalizacija s) throws Exception {
        OpstaSO promeniSpecijalizacija = new PromeniSpecijalizacija();
        promeniSpecijalizacija.execute(s);
    }

    public void kreirajPacijent(Pacijent p) throws Exception {
        OpstaSO kreirajP = new KreirajPacijent();
        kreirajP.execute(p);
    }

    public ArrayList<Pacijent> vratiListuSviPacijent(Pacijent p) throws Exception {
        OpstaSO vratiListuSviPacijent = new VratiListuSviPacijenti();
        return (ArrayList<Pacijent>) vratiListuSviPacijent.execute(p);
    }

    public ArrayList<Pacijent> vratiListuNekiPacijent(Pacijent p) throws Exception {
        OpstaSO vratiListuNekiPacijent = new VratiListuPacijent();
        return (ArrayList<Pacijent>) vratiListuNekiPacijent.execute(p);
    }

    public void obrisiPacijent(Pacijent p) throws Exception {
        OpstaSO obrisiPacijent = new ObrisiPacijent();
        obrisiPacijent.execute(p);
    }

    public void promeniPacijent(Pacijent p) throws Exception {
        OpstaSO promeniPacijent = new PromeniPacijent();
        promeniPacijent.execute(p);
    }
    
    public void kreirajRacun(Racun r) throws Exception {
        OpstaSO kreirajR = new KreirajRacun();
        r.setStomatolog(prijavljeni);
        kreirajR.execute(r);
    }

    public ArrayList<Racun> vratiListuSviRacun(Racun r) throws Exception {
        OpstaSO vratiListuSviRacun = new VratiListuRacun();
        return (ArrayList<Racun>) vratiListuSviRacun.execute(r);
    }

    public ArrayList<Racun> vratiListuNekiRacun(Racun r) throws Exception {
        OpstaSO vratiListuNekiRacun = new VratiListuRacun();
        return (ArrayList<Racun>) vratiListuNekiRacun.execute(r);
    }

    public void promeniRacun(Racun r) throws Exception {
        OpstaSO promeniRacun = new PromeniRacun();
        promeniRacun.execute(r);
    }
    
    public ArrayList<StatistikaVrstaUsluge> vratiStatistikuUslugaPoMesecu() throws Exception {
        OpstaSO statistika = new VratiStatistikuUslugaPoMesecu();
        return (ArrayList<StatistikaVrstaUsluge>) statistika.execute(null);
    }

    public ArrayList<StatistikaPacijent> vratiTopPacijente(Integer brojPacijenata) throws Exception {
        OpstaSO topPacijenti = new VratiTopPacijente();
        return (ArrayList<StatistikaPacijent>) topPacijenti.execute(brojPacijenata);
    }
    
}
