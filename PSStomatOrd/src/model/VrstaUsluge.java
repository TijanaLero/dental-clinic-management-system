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
public class VrstaUsluge implements OpstiDomenskiObjekat, Serializable {

    private int idVrstaUsluge;
    private String naziv;
    private String opis;
    private double cijena;

    public VrstaUsluge() {
    }

    public VrstaUsluge(String naziv, String opis, double cijena) {
        this.naziv = naziv;
        this.opis = opis;
        this.cijena = cijena;
    }

    public VrstaUsluge(int idVrstaUsluge, String naziv, String opis, double cijena) {
        this.idVrstaUsluge = idVrstaUsluge;
        this.naziv = naziv;
        this.opis = opis;
        this.cijena = cijena;
    }

    public int getIdVrstaUsluge() {
        return idVrstaUsluge;
    }

    public void setIdVrstaUsluge(int idVrstaUsluge) {
        this.idVrstaUsluge = idVrstaUsluge;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    
    
    @Override
    public String vratiVrednostiAtributa() {
        return "'" + naziv + "', '" + opis + "', " + cijena;

    }

    @Override
    public String postaviVrednostiAtributa() {
        return "naziv = '" + naziv + "', opis = '" + opis + "', cijena = " + cijena;

    }

    @Override
    public String vratiImeKlase() {
        return "VrstaUsluge";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            this.idVrstaUsluge = rs.getInt("idVrstaUsluge");
            this.naziv = rs.getString("naziv");
            this.opis = rs.getString("opis");
            this.cijena = rs.getDouble("cijena");
            return true;

        } catch (SQLException ex) {
            Logger.getLogger(VrstaUsluge.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        StringBuilder sb = new StringBuilder("");
        sb.append(" idVrstaUsluge = ").append(idVrstaUsluge);
        return sb.toString();
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE 1=1");
        
        if(idVrstaUsluge!=0){
            sb.append(" AND idVrstaUsluge = ").append(idVrstaUsluge);
        }
        
        if (naziv != null && !naziv.isEmpty()) {
            sb.append(" AND naziv LIKE '%").append(naziv).append("%'");
         }
         
         if (opis != null && !opis.isEmpty()) {
            sb.append(" AND opis LIKE '%").append(opis).append("%'");
         }
        
        if (cijena!=0) {
            sb.append(" AND cijena = ").append(cijena);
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
        return "naziv, opis, cijena";
    }

    @Override
    public void postaviID(int ID) {
        setIdVrstaUsluge(ID);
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
        //return "ID: " + idVrstaUsluge + ", naziv: " + naziv + ", opis: " + opis + ", cijena: " + cijena;
        return naziv;
    }


    
}
