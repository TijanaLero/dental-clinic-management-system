/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.net.Socket;
import model.communication.*;

/**
 *
 * @author Lero
 */
public class Communication {
    private static Communication instance;
    private Socket socket;
    
    private Communication(){
        
    }
    
    public static Communication getInstance(){
        if (instance == null) instance = new Communication();
        return instance;
    }
    
    public void setSocket(Socket socket) {
        this.socket = socket;
    }

    public Socket getSocket() {
        return socket;
    }
    
    public Response prijaviStomatologa(Request request) throws Exception{
        new Sender(socket).send(request);
        System.out.println("Zahtjev za prijavom na sistem je poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response kreirajVrstaUsluge(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za kreiranje vrste usluge poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response vratiListuSviVrstaUsluge(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za svim vrstama usluga poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response obrisiVrstaUsluge(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za brisanjem vrste usluge poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response promeniVrstaUsluge(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za promjenom vrste usluge poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response kreirajTipPacijenta(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za kreiranje tipa pacijenta poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response promeniTipPacijenta(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za promjenom tipa pacijenta poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response obrisiTipPacijenta(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za brisanjem tipa pacijenta poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response vratiListuSviTipPacijenta(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za svim tipovima pacijenata poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response kreirajStomatolog(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za kreiranje stomatologa poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response promeniStomatolog(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za promjenom stomatologa poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response obrisiStomatolog(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za brisanjem stomatologa poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response vratiListuSviStomatolog(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za svim stomatolozima poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response kreirajSpecijalizacija(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za kreiranje specijalizacije poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response promeniSpecijalizacija(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za promjenom specijalizacije poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response obrisiSpecijalizacija(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za brisanjem specijalizacije poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response vratiListuSviSpecijalizacija(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za svim specijalizacijama poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response kreirajPacijent(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za kreiranje pacijenta poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response promeniPacijent(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za promjenom pacijenta poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response obrisiPacijent(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za brisanjem pacijenta poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response vratiListuSviPacijent(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za svim pacijentima poslat...");
        return (Response) new Receiver(socket).receive();
    }
    
    public Response kreirajRacun(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za kreiranje racuna poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response promeniRacun(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za promjenom racuna poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response vratiListuSviRacun(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za svim racunima poslat...");
        return (Response) new Receiver(socket).receive();
    }
    
    public Response vratiStatistikuUslugaPoMesecu(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za statistikom usluga po mesecu poslat...");
        return (Response) new Receiver(socket).receive();
    }

    public Response vratiTopPacijente(Request request) throws Exception {
        new Sender(socket).send(request);
        System.out.println("Zahtjev za top pacijentima poslat...");
        return (Response) new Receiver(socket).receive();
    }
}
