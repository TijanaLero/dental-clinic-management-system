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
public class Pacijent implements OpstiDomenskiObjekat, Serializable {

    private int idPacijent;
    private String ime;
    private String prezime;
    private String brTel;
    private TipPacijenta tipPacijenta;

    public Pacijent() {
    }

    public Pacijent(String ime, String prezime, String brTel, TipPacijenta tipPacijenta) {
        this.ime = ime;
        this.prezime = prezime;
        this.brTel = brTel;
        this.tipPacijenta = tipPacijenta;
    }
    
    

    public Pacijent(int idPacijent, String ime, String prezime, String brTel, TipPacijenta tipPacijenta) {
        this.idPacijent = idPacijent;
        this.ime = ime;
        this.prezime = prezime;
        this.brTel = brTel;
        this.tipPacijenta = tipPacijenta;
    }

    public int getIdPacijent() {
        return idPacijent;
    }

    public void setIdPacijent(int idPacijent) {
        this.idPacijent = idPacijent;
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

    public String getBrTel() {
        return brTel;
    }

    public void setBrTel(String brTel) {
        this.brTel = brTel;
    }

    public TipPacijenta getTipPacijenta() {
        return tipPacijenta;
    }

    public void setTipPacijenta(TipPacijenta tipPacijenta) {
        this.tipPacijenta = tipPacijenta;
    } 
    
    @Override
    public String vratiVrednostiAtributa() {
        return "'" + ime + "', '" + prezime + "', '" + brTel + "', " + tipPacijenta.getIdTipPacijenta();
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "ime = '" + ime + "', prezime = '" + prezime + "', brTel = '" + brTel + "', idTipPacijenta = " + tipPacijenta.getIdTipPacijenta();

    }

    @Override
    public String vratiImeKlase() {
        return "Pacijent";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            this.idPacijent = rs.getInt("idPacijent");
            this.ime = rs.getString("ime");
            this.prezime = rs.getString("prezime");
            this.tipPacijenta = new TipPacijenta();
            this.tipPacijenta.setIdTipPacijenta(rs.getInt("idTipPacijenta"));
            this.brTel = rs.getString("brTel");
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(Pacijent.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        StringBuilder sb = new StringBuilder("");
        sb.append(" idPacijent = ").append(idPacijent);
        return sb.toString();
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE 1=1");
        
        if(idPacijent!=0){
            sb.append(" AND idPacijent = ").append(idPacijent);
        }
        
         if (ime != null && !ime.isEmpty()) {
        sb.append(" AND ime LIKE '%").append(ime).append("%'");
         }
         
          if (prezime != null && !prezime.isEmpty()) {
        sb.append(" AND prezime LIKE '%").append(prezime).append("%'");
         }
           
          if (brTel != null && !brTel.isEmpty()) {
        sb.append(" AND brTel LIKE '%").append(brTel).append("%'");
         }
          
         if (tipPacijenta != null) {
        sb.append(" AND idTipPacijenta = ").append(tipPacijenta.getIdTipPacijenta());
         }
        return sb.toString();
    }

    @Override
    public String vratiAtributPretrazivanja() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiUslovZaJednog() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiNaziveAtributa() {
        return "ime, prezime, brTel, idTipPacijenta";
    }

    @Override
    public void postaviID(int ID) {
        setIdPacijent(ID);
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

    @Override
    public String toString() {
        return idPacijent + "| " + ime + " " + prezime;
    }

 
    
}
