/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.logic;

import communication.Communication;
import java.util.ArrayList;
import model.*;
import model.communication.*;

/**
 *
 * @author Lero
 */
public class UIController {
    private static UIController instance;

    private UIController() {
    }
    
    
     public static UIController getInstance(){
        if(instance==null){
            instance=new UIController();
        }
        return instance;
    }
     
     public Stomatolog prijaviStomatolog(String username, String password) throws Exception{
        Stomatolog stomatolog = new Stomatolog();
        stomatolog.setUsername(username);
        stomatolog.setPassword(password);
        
        Request request = new Request(Operation.LOGIN, stomatolog);
        Response response = Communication.getInstance().prijaviStomatologa(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return stomatolog;
        }
        else{
            throw response.getException();
        }
                
    }

    public void kreirajVrstaUsluge(VrstaUsluge vu) throws Exception {
        Request request = new Request(Operation.KREIRAJ_VRSTA_USLUGE, vu);
        Response response = Communication.getInstance().kreirajVrstaUsluge(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            
        }
        else{
            throw response.getException();
        }
    }
    
    public ArrayList<VrstaUsluge> vratiListuSviVrstaUsluge(VrstaUsluge vu) throws Exception{
        Request request = new Request(Operation.LISTA_SVI_VRSTA_USLUGE, vu);
        Response response = Communication.getInstance().vratiListuSviVrstaUsluge(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<VrstaUsluge>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }
    
     public ArrayList<VrstaUsluge> vratiListuNekiVrstaUsluge(VrstaUsluge vu) throws Exception{
        Request request = new Request(Operation.LISTA_NEKI_VRSTA_USLUGE, vu);
        Response response = Communication.getInstance().vratiListuSviVrstaUsluge(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<VrstaUsluge>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }
    
   public void obrisiVrstaUsluge(VrstaUsluge vu) throws Exception{
       Request request = new Request(Operation.OBRISI_VRSTA_USLUGE, vu);
       Response response = Communication.getInstance().obrisiVrstaUsluge(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
   }

    public void promeniVrstaUsluge(VrstaUsluge vu) throws Exception {
        Request request = new Request(Operation.PROMENI_VRSTA_USLUGE, vu);
        Response response = Communication.getInstance().promeniVrstaUsluge(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }

    public void kreirajTipPacijenta(TipPacijenta tp) throws Exception {   
        Request request = new Request(Operation.KREIRAJ_TIP_PACIJENTA, tp);
        Response response = Communication.getInstance().kreirajTipPacijenta(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            
        }
        else{
            throw response.getException();
        }
    }
    
    public void promeniTipPacijenta(TipPacijenta tp) throws Exception {
        Request request = new Request(Operation.PROMENI_TIP_PACIJENTA, tp);
        Response response = Communication.getInstance().promeniTipPacijenta(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }

    public void obrisiTipPacijenta(TipPacijenta tp) throws Exception {
        Request request = new Request(Operation.OBRISI_TIP_PACIJENTA, tp);
        Response response = Communication.getInstance().obrisiTipPacijenta(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<TipPacijenta> vratiListuSviTipPacijenta(TipPacijenta tipPacijenta) throws Exception {
        Request request = new Request(Operation.LISTA_SVI_TIP_PACIJENTA, tipPacijenta);
        Response response = Communication.getInstance().vratiListuSviTipPacijenta(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<TipPacijenta>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<TipPacijenta> vratiListuNekiTipPacijenta(TipPacijenta tp) throws Exception {
        Request request = new Request(Operation.LISTA_NEKI_TIP_PACIJENTA, tp);
        Response response = Communication.getInstance().vratiListuSviTipPacijenta(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<TipPacijenta>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }

    public void kreirajStomatolog(Stomatolog s) throws Exception {
        Request request = new Request(Operation.KREIRAJ_STOMATOLOG, s);
        Response response = Communication.getInstance().kreirajStomatolog(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            
        }
        else{
            throw response.getException();
        }
    }

    public void promeniStomatolog(Stomatolog s) throws Exception {
        Request request = new Request(Operation.PROMENI_STOMATOLOG, s);
        Response response = Communication.getInstance().promeniStomatolog(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }
    public void obrisiStomatolog(Stomatolog s) throws Exception {
        Request request = new Request(Operation.OBRISI_STOMATOLOG, s);
        Response response = Communication.getInstance().obrisiStomatolog(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<Stomatolog> vratiListuSviStomatolog(Stomatolog s) throws Exception {
        Request request = new Request(Operation.LISTA_SVI_STOMATOLOG, s);
        Response response = Communication.getInstance().vratiListuSviStomatolog(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Stomatolog>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<Stomatolog> vratiListuNekiStomatolog(Stomatolog s) throws Exception {
        Request request = new Request(Operation.LISTA_NEKI_STOMATOLOG, s);
        Response response = Communication.getInstance().vratiListuSviStomatolog(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Stomatolog>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }

    public void kreirajSpecijalizacija(Specijalizacija s) throws Exception {
        Request request = new Request(Operation.KREIRAJ_SPECIJALIZACIJA, s);
        Response response = Communication.getInstance().kreirajSpecijalizacija(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            
        }
        else{
            throw response.getException();
        }
    }

    public void promeniSpecijalizacija(Specijalizacija s) throws Exception {
        Request request = new Request(Operation.PROMENI_SPECIJALIZACIJA, s);
        Response response = Communication.getInstance().promeniSpecijalizacija(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }
    
    public void obrisiSpecijalizacija(Specijalizacija s) throws Exception {
        Request request = new Request(Operation.OBRISI_SPECIJALIZACIJA, s);
        Response response = Communication.getInstance().obrisiSpecijalizacija(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<Specijalizacija> vratiListuSviSpecijalizacija(Specijalizacija s) throws Exception {
        Request request = new Request(Operation.LISTA_SVI_SPECIJALIZACIJA, s);
        Response response = Communication.getInstance().vratiListuSviSpecijalizacija(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Specijalizacija>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<Specijalizacija> vratiListuNekiSpecijalizacija(Specijalizacija s) throws Exception {
        Request request = new Request(Operation.LISTA_NEKI_SPECIJALIZACIJA, s);
        Response response = Communication.getInstance().vratiListuSviSpecijalizacija(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Specijalizacija>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }

    public void kreirajPacijent(Pacijent p) throws Exception {
        Request request = new Request(Operation.KREIRAJ_PACIJENT, p);
        Response response = Communication.getInstance().kreirajPacijent(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            
        }
        else{
            throw response.getException();
        }
    }

    public void promeniPacijent(Pacijent p) throws Exception {
        Request request = new Request(Operation.PROMENI_PACIJENT, p);
        Response response = Communication.getInstance().promeniPacijent(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }
    
    public void obrisiPacijent(Pacijent p) throws Exception {
        Request request = new Request(Operation.OBRISI_PACIJENT, p);
        Response response = Communication.getInstance().obrisiPacijent(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<Pacijent> vratiListuSviPacijent(Pacijent p) throws Exception {
        Request request = new Request(Operation.LISTA_SVI_PACIJENT, p);
        Response response = Communication.getInstance().vratiListuSviPacijent(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Pacijent>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<Pacijent> vratiListuNekiPacijent(Pacijent p) throws Exception {
        Request request = new Request(Operation.LISTA_NEKI_PACIJENT, p);
        Response response = Communication.getInstance().vratiListuSviPacijent(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Pacijent>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }

    public void kreirajRacun(Racun r) throws Exception {
        Request request = new Request(Operation.KREIRAJ_RACUN, r);
        Response response = Communication.getInstance().kreirajRacun(request);
        
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            
        }
        else{
            throw response.getException();
        }
    }
    
    public void promeniRacun(Racun r) throws Exception {
        Request request = new Request(Operation.PROMENI_RACUN, r);
        Response response = Communication.getInstance().promeniRacun(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<Racun> vratiListuSviRacun(Racun r) throws Exception {
        Request request = new Request(Operation.LISTA_SVI_RACUN, r);
        Response response = Communication.getInstance().vratiListuSviRacun(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Racun>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<Racun> vratiListuNekiRacun(Racun r) throws Exception {
        Request request = new Request(Operation.LISTA_NEKI_RACUN, r);
        Response response = Communication.getInstance().vratiListuSviRacun(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<Racun>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }
    
    public ArrayList<StatistikaVrstaUsluge> vratiStatistikuUslugaPoMesecu() throws Exception {
        Request request = new Request(Operation.STATISTIKA_USLUGE_PO_MESECU, null);
        Response response = Communication.getInstance().vratiStatistikuUslugaPoMesecu(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<StatistikaVrstaUsluge>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }

    public ArrayList<StatistikaPacijent> vratiTopPacijente(int brojPacijenata) throws Exception {
        Request request = new Request(Operation.STATISTIKA_TOP_PACIJENTI, brojPacijenata);
        Response response = Communication.getInstance().vratiTopPacijente(request);
        if(response.getResponseType().equals(ResponseType.SUCCESS)){
            return (ArrayList<StatistikaPacijent>) response.getResult();
        }
        else{
            throw response.getException();
        }
    }
}
