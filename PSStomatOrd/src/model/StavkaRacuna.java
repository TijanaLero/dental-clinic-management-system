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
public class StavkaRacuna implements Serializable, OpstiDomenskiObjekat {

    private Racun racun;
    private VrstaUsluge vrstaUsluge;
    private int rb;
    private int kolicina;
    private double iznos;
    private double cijena;
    private String napomena;

    public StavkaRacuna() {
    }

    public StavkaRacuna(Racun racun, VrstaUsluge vrstaUsluge) {
        this.racun = racun;
        this.vrstaUsluge = vrstaUsluge;
    }

    public StavkaRacuna(Racun racun, VrstaUsluge vrstaUsluge, int rb, int kolicina, double iznos, double cijena, String napomena) {
        this.racun = racun;
        this.vrstaUsluge = vrstaUsluge;
        this.rb = rb;
        this.kolicina = kolicina;
        this.iznos = iznos;
        this.cijena = cijena;
        this.napomena = napomena;
    }

    public Racun getRacun() {
        return racun;
    }

    public void setRacun(Racun racun) {
        this.racun = racun;
    }

    public VrstaUsluge getVrstaUsluge() {
        return vrstaUsluge;
    }

    public void setVrstaUsluge(VrstaUsluge vrstaUsluge) {
        this.vrstaUsluge = vrstaUsluge;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public double getIznos() {
        return iznos;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    public String getNapomena() {
        return napomena;
    }

    public void setNapomena(String napomena) {
        this.napomena = napomena;
    }
  
    @Override
    public String vratiVrednostiAtributa() {
        StringBuilder sb = new StringBuilder("");
        sb.append(racun.getIdRacun()).append(", ");
        sb.append(rb).append(", ");
        sb.append(vrstaUsluge.getIdVrstaUsluge()).append(", ");
        sb.append(kolicina).append(", ");
        sb.append(iznos).append(", ");
        sb.append(cijena).append(", ");
        sb.append("'").append(napomena).append("'");

        return sb.toString();
    }

    @Override
    public String postaviVrednostiAtributa() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiImeKlase() {
        return "StavkaRacuna";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            VrstaUsluge vu = new VrstaUsluge();
            vu.setIdVrstaUsluge(rs.getInt("vu.idVrstaUsluge"));
            vu.setNaziv(rs.getString("vu.naziv"));
            vu.setOpis(rs.getString("vu.opis"));
            vu.setCijena(rs.getDouble("vu.cijena"));
            
            this.rb = rs.getInt("sr.rb");
            this.vrstaUsluge = vu;
            this.kolicina = rs.getInt("sr.kolicina");
            this.iznos = rs.getDouble("sr.iznos");
            this.cijena = rs.getDouble("sr.cijena");
            this.napomena = rs.getString("sr.napomena");

        } catch (SQLException ex) {
            Logger.getLogger(StavkaRacuna.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return true;
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        StringBuilder sb = new StringBuilder("");
        sb.append(" idRacun = ").append(racun.getIdRacun());
        return sb.toString();
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE sr.idRacun = " + racun.getIdRacun());  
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
        return "idRacun, rb, idVrstaUsluge, kolicina, iznos, cijena, napomena";
    }

    @Override
    public void postaviID(int ID) {
        setRb(ID);
    }

    @Override
    public String vratiAlijas() {
        return "sr";
    }

    @Override
    public String vratiJoin() {
        return "JOIN vrstausluge vu ON vu.idVrstaUsluge = sr.idVrstaUsluge";
    }

    @Override
    public String vratiSelectZaSlozeniSlog() {
        return  "sr.idRacun, sr.rb, sr.kolicina, sr.iznos, sr.cijena, sr.napomena, " +
               "vu.idVrstaUsluge, vu.naziv, vu.opis, vu.cijena";
    }


    
    
}
