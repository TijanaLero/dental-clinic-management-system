/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Lero
 */
public class TipPacijenta implements OpstiDomenskiObjekat, Serializable {

    private int idTipPacijenta;
    private String nazivKategorije;

    public TipPacijenta() {
    }

    public TipPacijenta(String nazivKategorije) {
        this.nazivKategorije = nazivKategorije;
    }

    public TipPacijenta(int idTipPacijenta, String nazivKategorije) {
        this.idTipPacijenta = idTipPacijenta;
        this.nazivKategorije = nazivKategorije;
    }

    public int getIdTipPacijenta() {
        return idTipPacijenta;
    }

    public void setIdTipPacijenta(int idTipPacijenta) {
        this.idTipPacijenta = idTipPacijenta;
    }

    public String getNazivKategorije() {
        return nazivKategorije;
    }

    public void setNazivKategorije(String nazivKategorije) {
        this.nazivKategorije = nazivKategorije;
    }
    
    @Override
    public String vratiVrednostiAtributa() {
        return "'" + nazivKategorije + "'";
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "nazivKategorije = '" + nazivKategorije + "'";
    }

    @Override
    public String vratiImeKlase() {
        return "TipPacijenta";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            this.idTipPacijenta = rs.getInt("idTipPacijenta");
            this.nazivKategorije = rs.getString("nazivKategorije");
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(TipPacijenta.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        return "idTipPacijenta = " + idTipPacijenta;
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE 1=1");
        
        if(idTipPacijenta!=0){
            sb.append(" AND idTipPacijenta = ").append(idTipPacijenta);
        }
        
         if (nazivKategorije != null && !nazivKategorije.isEmpty()) {
        sb.append(" AND nazivKategorije LIKE '%").append(nazivKategorije).append("%'");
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
        return "nazivKategorije";
    }

    @Override
    public String toString() {
        return nazivKategorije;
    }
 
    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof TipPacijenta)) return false;
    TipPacijenta that = (TipPacijenta) o;
    return this.getIdTipPacijenta()== that.getIdTipPacijenta();
    }
    
    @Override
    public void postaviID(int ID) {
        setIdTipPacijenta(ID);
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
