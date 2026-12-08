/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threads;

import constants.MyServerConstants;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Lero
 */
public class ServerThread extends Thread {
    
    private ServerSocket serverSocket;
    List<HandleClientThread> clients;

    public ServerThread() throws IOException  {
        Properties properties = new Properties();
        properties.load(new FileInputStream("config/server.properties"));
        serverSocket = new ServerSocket(Integer.parseInt(properties.getProperty(MyServerConstants.DB_CONFIG_PORT)));
        clients = new ArrayList<>();
    }

    @Override
    public void run() {
        while(!serverSocket.isClosed()){
            try {
                System.out.println("Cekam klijente...");
                Socket socket = serverSocket.accept();
                HandleClientThread thread = new HandleClientThread(socket);
                thread.start();
                clients.add(thread);
                System.out.println("Klijent povezan!");
            }catch(SocketException ex){
                System.out.println("Serverski socket je zatvoren ili je doslo do greske!");
            } 
            catch (IOException ex) {
                Logger.getLogger(ServerThread.class.getName()).log(Level.SEVERE, null, ex);
            }
           
        }
        
         stopAllThreads();
    }

    public ServerSocket getServerSocket() {
        return serverSocket;
    }
    
      private void stopAllThreads(){
        for (HandleClientThread client : clients) {
            try {
                client.getSocket().close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
}
