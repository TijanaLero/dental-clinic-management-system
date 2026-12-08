/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.net.Socket;
import logic.Controller;
import model.communication.*;
import model.*;


/**
 *
 * @author Lero
 */

public class HandleClientThread extends Thread {
    
    private Socket socket;

    public HandleClientThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
       
        while (!socket.isClosed()){
            try {
                
                Request request = (Request) new Receiver(socket).receive();
                Response response = handleRequest(request);
                
                (new Sender(socket)).send(response);
               
            } catch (Exception ex) {
               
                System.out.println("Klijent se odvezao ili je doslo do greske");
                break;
            }
        }
        
        try {
            socket.close();
        } catch (IOException ex) {
            Logger.getLogger(HandleClientThread.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Socket getSocket() {
        return socket;
    }

    private Response handleRequest(Request request) {
        Operation operation = request.getOperation();
        switch (operation) {
            case LOGIN:
                return login(request);
            case KREIRAJ_VRSTA_USLUGE:
                return kreirajVrstaUsluge(request);          
            case LISTA_SVI_VRSTA_USLUGE:
                return vratiListaSviVrstaUsluge(request);
            case LISTA_NEKI_VRSTA_USLUGE:
                return vratiListaNekiVrstaUsluge(request);    
            case OBRISI_VRSTA_USLUGE:
                return obrisiVrstaUsluge(request);
            case PROMENI_VRSTA_USLUGE:
                return promeniVrstaUsluge(request);
            case KREIRAJ_TIP_PACIJENTA:
                return kreirajTipPacijenta(request);
            case LISTA_SVI_TIP_PACIJENTA:
                return vratiListaSviTipPacijenta(request);
            case LISTA_NEKI_TIP_PACIJENTA:
                return vratiListaNekiTipPacijenta(request);    
            case OBRISI_TIP_PACIJENTA:
                return obrisiTipPacijenta(request);
            case PROMENI_TIP_PACIJENTA:
                return promeniTipPacijenta(request);
            case KREIRAJ_STOMATOLOG:
                return kreirajStomatolog(request);
            case LISTA_SVI_STOMATOLOG:
                return vratiListaSviStomatolog(request);
            case LISTA_NEKI_STOMATOLOG:
                return vratiListaNekiStomatolog(request);    
            case OBRISI_STOMATOLOG:
                return obrisiStomatolog(request);
            case PROMENI_STOMATOLOG:
                return promeniStomatolog(request);
            case KREIRAJ_SPECIJALIZACIJA:
                return kreirajSpecijalizacija(request);
            case LISTA_SVI_SPECIJALIZACIJA:
                return vratiListaSviSpecijalizacija(request);
            case LISTA_NEKI_SPECIJALIZACIJA:
                return vratiListaNekiSpecijalizacija(request);    
            case OBRISI_SPECIJALIZACIJA:
                return obrisiSpecijalizacija(request);
            case PROMENI_SPECIJALIZACIJA:
                return promeniSpecijalizacija(request);
            case KREIRAJ_PACIJENT:
                return kreirajPacijent(request);
            case LISTA_SVI_PACIJENT:
                return vratiListaSviPacijent(request);
            case LISTA_NEKI_PACIJENT:
                return vratiListaNekiPacijent(request);    
            case OBRISI_PACIJENT:
                return obrisiPacijent(request);
            case PROMENI_PACIJENT:
                return promeniPacijent(request);
            case KREIRAJ_RACUN:
                return kreirajRacun(request);
            case LISTA_SVI_RACUN:
                return vratiListaSviRacun(request);
            case LISTA_NEKI_RACUN:
                return vratiListaNekiRacun(request);    
            case PROMENI_RACUN:
                return promeniRacun(request);
            case STATISTIKA_USLUGE_PO_MESECU:
                return vratiStatistikuUslugaPoMesecu(request);
            case STATISTIKA_TOP_PACIJENTI:
                return vratiTopPacijente(request);
            default:
                return null;
        }
    }

    private Response login(Request request) {
        Response response = new Response();
        Stomatolog stomatolog = (Stomatolog) request.getArgument();
       
        try {
            stomatolog = Controller.getInstance().prijaviStomatolog(stomatolog);
            
            System.out.println("Stomatolog uspesno prijavljen!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(stomatolog);
        }  
        catch (Exception ex) {
            System.out.println("Stomatolog nije uspesno prijavljen!");
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response kreirajVrstaUsluge(Request request) {
        Response response = new Response();
        VrstaUsluge vu = (VrstaUsluge) request.getArgument();
        
        try {
            Controller.getInstance().kreirajVrstaUsluge(vu);
            System.out.println("Uspjesno kreirana vrsta usluge!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaSviVrstaUsluge(Request request) {
        Response response = new Response();
        VrstaUsluge vu = (VrstaUsluge) request.getArgument();
        ArrayList<VrstaUsluge> listaSviVrstaUsluge;
         
        try {
            listaSviVrstaUsluge = Controller.getInstance().vratiListuSviVrstaUsluge(vu);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaSviVrstaUsluge);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }
    
    private Response vratiListaNekiVrstaUsluge(Request request) {
        Response response = new Response();
        VrstaUsluge vu = (VrstaUsluge) request.getArgument();
        ArrayList<VrstaUsluge> listaNekiVrstaUsluge;
         
        try {
            listaNekiVrstaUsluge = Controller.getInstance().vratiListuNekiVrstaUsluge(vu);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaNekiVrstaUsluge);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiVrstaUsluge(Request request) {
        Response response = new Response();
        VrstaUsluge vu = (VrstaUsluge) request.getArgument();
         
        try {
            Controller.getInstance().obrisiVrstaUsluge(vu);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniVrstaUsluge(Request request) {
        Response response = new Response();
        VrstaUsluge vu = (VrstaUsluge) request.getArgument();
         
        try {
            Controller.getInstance().promeniVrstaUsluge(vu);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;
    }

    private Response kreirajTipPacijenta(Request request) {
        Response response = new Response();
        TipPacijenta tp = (TipPacijenta) request.getArgument();
        
        try {
            Controller.getInstance().kreirajTipPacijenta(tp);
            System.out.println("Uspjesno kreiran tip pacijenta!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaSviTipPacijenta(Request request) {
        Response response = new Response();
        TipPacijenta tp = (TipPacijenta) request.getArgument();
        ArrayList<TipPacijenta> listaSviTipPacijenta;
         
        try {
            listaSviTipPacijenta = Controller.getInstance().vratiListuSviTipPacijenta(tp);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaSviTipPacijenta);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaNekiTipPacijenta(Request request) {
        Response response = new Response();
        TipPacijenta tp = (TipPacijenta) request.getArgument();
        ArrayList<TipPacijenta> listaNekiTipPacijenta;
         
        try {
            listaNekiTipPacijenta = Controller.getInstance().vratiListuNekiTipPacijenta(tp);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaNekiTipPacijenta);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiTipPacijenta(Request request) {
        Response response = new Response();
        TipPacijenta tp = (TipPacijenta) request.getArgument();
         
        try {
            Controller.getInstance().obrisiTipPacijenta(tp);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniTipPacijenta(Request request) {
        Response response = new Response();
        TipPacijenta tp = (TipPacijenta) request.getArgument();
         
        try {
            Controller.getInstance().promeniTipPacijenta(tp);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;
    }

    private Response kreirajStomatolog(Request request) {
        Response response = new Response();
        Stomatolog s = (Stomatolog) request.getArgument();
        
        try {
            Controller.getInstance().kreirajStomatolog(s);
            System.out.println("Uspjesno kreiran stomatolog!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaSviStomatolog(Request request) {
        Response response = new Response();
        Stomatolog s = (Stomatolog) request.getArgument();
        ArrayList<Stomatolog> listaSviStomatolog;
         
        try {
            listaSviStomatolog = Controller.getInstance().vratiListuSviStomatolog(s);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaSviStomatolog);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaNekiStomatolog(Request request) {
        Response response = new Response();
        Stomatolog s = (Stomatolog) request.getArgument();
        ArrayList<Stomatolog> listaNekiStomatolog;
         
        try {
            listaNekiStomatolog = Controller.getInstance().vratiListuNekiStomatolog(s);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaNekiStomatolog);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiStomatolog(Request request) {
        Response response = new Response();
        Stomatolog s = (Stomatolog) request.getArgument();
         
        try {
            Controller.getInstance().obrisiStomatolog(s);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniStomatolog(Request request) {
        Response response = new Response();
        Stomatolog s = (Stomatolog) request.getArgument();
         
        try {
            Controller.getInstance().promeniStomatolog(s);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;
    }

    private Response kreirajSpecijalizacija(Request request) {
        Response response = new Response();
        Specijalizacija s = (Specijalizacija) request.getArgument();
        
        try {
            Controller.getInstance().kreirajSpecijalizacija(s);
            System.out.println("Uspjesno kreirana specijalizacija!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaSviSpecijalizacija(Request request) {
        Response response = new Response();
        Specijalizacija s = (Specijalizacija) request.getArgument();
        ArrayList<Specijalizacija> listaSviSpecijalizacija;
         
        try {
            listaSviSpecijalizacija = Controller.getInstance().vratiListuSviSpecijalizacija(s);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaSviSpecijalizacija);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaNekiSpecijalizacija(Request request) {
        Response response = new Response();
        Specijalizacija s = (Specijalizacija) request.getArgument();
        ArrayList<Specijalizacija> listaNekiSpecijalizacija;
         
        try {
            listaNekiSpecijalizacija = Controller.getInstance().vratiListuNekiSpecijalizacija(s);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaNekiSpecijalizacija);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiSpecijalizacija(Request request) {
        Response response = new Response();
        Specijalizacija s = (Specijalizacija) request.getArgument();
         
        try {
            Controller.getInstance().obrisiSpecijalizacija(s);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniSpecijalizacija(Request request) {
        Response response = new Response();
        Specijalizacija s = (Specijalizacija) request.getArgument();
         
        try {
            Controller.getInstance().promeniSpecijalizacija(s);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;
    }
    
    private Response kreirajPacijent(Request request) {
        Response response = new Response();
        Pacijent p = (Pacijent) request.getArgument();
        
        try {
            Controller.getInstance().kreirajPacijent(p);
            System.out.println("Uspjesno kreiran pacijent!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaSviPacijent(Request request) {
        Response response = new Response();
        Pacijent p = (Pacijent) request.getArgument();
        ArrayList<Pacijent> listaSviPacijent;
         
        try {
            listaSviPacijent = Controller.getInstance().vratiListuSviPacijent(p);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaSviPacijent);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaNekiPacijent(Request request) {
        Response response = new Response();
        Pacijent p = (Pacijent) request.getArgument();
        ArrayList<Pacijent> listaNekiPacijent;
         
        try {
            listaNekiPacijent = Controller.getInstance().vratiListuNekiPacijent(p);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaNekiPacijent);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response obrisiPacijent(Request request) {
        Response response = new Response();
        Pacijent p = (Pacijent) request.getArgument();
         
        try {
            Controller.getInstance().obrisiPacijent(p);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniPacijent(Request request) {
        Response response = new Response();
        Pacijent p = (Pacijent) request.getArgument();
         
        try {
            Controller.getInstance().promeniPacijent(p);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;
    }
    
    private Response kreirajRacun(Request request) {
        Response response = new Response();
        Racun r = (Racun) request.getArgument();
        
        try {
            Controller.getInstance().kreirajRacun(r);
            System.out.println("Uspjesno kreiran racun!");
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaSviRacun(Request request) {
        Response response = new Response();
        Racun r = (Racun) request.getArgument();
        ArrayList<Racun> listaSviRacun;
         
        try {
            listaSviRacun = Controller.getInstance().vratiListuSviRacun(r);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaSviRacun);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiListaNekiRacun(Request request) {
        Response response = new Response();
        Racun r = (Racun) request.getArgument();
        ArrayList<Racun> listaNekiRacun;
         
        try {
            listaNekiRacun = Controller.getInstance().vratiListuNekiRacun(r);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(listaNekiRacun);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response promeniRacun(Request request) {
        Response response = new Response();
        Racun r = (Racun) request.getArgument();
         
        try {
            Controller.getInstance().promeniRacun(r);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(null);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        
        return response;
    }
    
    private Response vratiStatistikuUslugaPoMesecu(Request request) {
        Response response = new Response();

        try {
            ArrayList<StatistikaVrstaUsluge> statistika = Controller.getInstance().vratiStatistikuUslugaPoMesecu();
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(statistika);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }

    private Response vratiTopPacijente(Request request) {
        Response response = new Response();
        Integer brojPacijenata = (Integer) request.getArgument();

        try {
            ArrayList<StatistikaPacijent> statistika = Controller.getInstance().vratiTopPacijente(brojPacijenata);
            response.setResponseType(ResponseType.SUCCESS);
            response.setResult(statistika);
        } catch (Exception ex) {
            response.setResponseType(ResponseType.ERROR);
            response.setException(ex);
        }
        return response;
    }
}
