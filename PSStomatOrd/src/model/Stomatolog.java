/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Lero
 */
public class Stomatolog implements Serializable, OpstiDomenskiObjekat {
    
    private int idStomatolog;
    private String ime;
    private String prezime;
    private String username;
    private String brTel;
    private String password;

    public Stomatolog() {
    }

    public Stomatolog(String ime, String prezime, String username, String brTel, String password) {
        this.ime = ime;
        this.prezime = prezime;
        this.username = username;
        this.brTel = brTel;
        this.password = password;
    }

    public Stomatolog(int idStomatolog, String ime, String prezime, String username, String brTel, String password) {
        this.idStomatolog = idStomatolog;
        this.ime = ime;
        this.prezime = prezime;
        this.username = username;
        this.brTel = brTel;
        this.password = password;
    }

    public int getIdStomatolog() {
        return idStomatolog;
    }

    public void setIdStomatolog(int idStomatolog) {
        this.idStomatolog = idStomatolog;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getBrTel() {
        return brTel;
    }

    public void setBrTel(String brTel) {
        this.brTel = brTel;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return idStomatolog + "| " + ime + " " + prezime;
    }
    
    
    @Override
    public String vratiVrednostiAtributa() {
        return "'" + ime + "', '" + prezime + "', '" + brTel +  "', '" + username + "', '" +  password + "'";   
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "ime = '" + ime + "', prezime = '" + prezime + "'," + "username = '" + username + "', brTel = '" + brTel + "'";

    }

    @Override
    public String vratiImeKlase() {
        return "Stomatolog";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            this.idStomatolog = rs.getInt("idStomatolog");
            this.ime = rs.getString("ime");
            this.prezime = rs.getString("prezime");
            this.username = rs.getString("username");
            this.brTel = rs.getString("brTel");
            this.password = rs.getString("password");
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(Stomatolog.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        StringBuilder sb = new StringBuilder("");
        sb.append(" idStomatolog = ").append(idStomatolog);
        return sb.toString();
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE 1=1");
         
        if(idStomatolog!=0){
              sb.append(" AND idStomatolog = ").append(idStomatolog);
         }
         
        if (ime != null && !ime.isEmpty()) {
         sb.append(" AND ime LIKE '%").append(ime).append("%'");
         }
         
        if (prezime != null && !prezime.isEmpty()) {
        sb.append(" AND prezime LIKE '%").append(prezime).append("%'");
         }
        
        if (username != null && !username.isEmpty()) {
        sb.append(" AND username LIKE '%").append(username).append("%'");
         }
           
          if (brTel != null && !brTel.isEmpty()) {
        sb.append(" AND brTel LIKE '%").append(brTel).append("%'");
         }
                   
         return sb.toString();
    }

    @Override
    public String vratiAtributPretrazivanja() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiUslovZaJednog() {
        return "username = '" + username + "' AND password = '" + password + "'";
    }

    @Override
    public String vratiNaziveAtributa() {
        return "ime, prezime, brTel, username, password";

    }

    @Override
    public void postaviID(int ID) {
        setIdStomatolog(ID);

    }

    @Override
    public String vratiAlijas() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiJoin() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiSelectZaSlozeniSlog() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


    
}
