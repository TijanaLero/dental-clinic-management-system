/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Lero
 */
public class Racun implements OpstiDomenskiObjekat, Serializable {

    private int idRacun;
    private LocalDate datumIzdavanja;
    private double ukupnaCijena;
    private Stomatolog stomatolog;
    private Pacijent pacijent;
    private ArrayList<StavkaRacuna> stavke;
    private LocalDate datumOd;
    private LocalDate datumDo;
    
    public Racun(){
        stavke = new ArrayList<StavkaRacuna>();
    }

    public int getIdRacun() {
        return idRacun;
    }

    public void setIdRacun(int idRacun) {
        this.idRacun = idRacun;
    }

    public LocalDate getDatumOd() {
        return datumOd;
    }

    public void setDatumOd(LocalDate datumOd) {
        this.datumOd = datumOd;
    }

    public LocalDate getDatumDo() {
        return datumDo;
    }

    public void setDatumDo(LocalDate datumDo) {
        this.datumDo = datumDo;
    }

    public LocalDate getDatumIzdavanja() {
        return datumIzdavanja;
    }

    public void setDatumIzdavanja(LocalDate datumIzdavanja) {
        this.datumIzdavanja = datumIzdavanja;
    }

    public double getUkupnaCijena() {
        return ukupnaCijena;
    }

    public void setUkupnaCijena(double ukupnaCijena) {
        this.ukupnaCijena = ukupnaCijena;
    }

    public Stomatolog getStomatolog() {
        return stomatolog;
    }

    public void setStomatolog(Stomatolog stomatolog) {
        this.stomatolog = stomatolog;
    }

    public Pacijent getPacijent() {
        return pacijent;
    }

    public void setPacijent(Pacijent pacijent) {
        this.pacijent = pacijent;
    }

    public ArrayList<StavkaRacuna> getStavke() {
        return stavke;
    }

    public void setStavke(ArrayList<StavkaRacuna> stavke) {
        this.stavke = stavke;
    }  
    
    @Override
    public String vratiVrednostiAtributa() {
        StringBuilder sb = new StringBuilder("");
        sb.append("'" + datumIzdavanja.toString()+ "'").append(", ");
        sb.append(ukupnaCijena).append(", ");
        sb.append(stomatolog.getIdStomatolog()).append(", ");
        sb.append(pacijent.getIdPacijent());

        return sb.toString();
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "ukupnaCijena = "+ ukupnaCijena + ", idStomatolog = " + stomatolog.getIdStomatolog() + ", idPacijent = " + pacijent.getIdPacijent();
    }

    @Override
    public String vratiImeKlase() {
        return "Racun";
    }

    @Override
    public boolean napuni(ResultSet rs, ResultSet rs1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            Stomatolog s = new Stomatolog();
            s.setIdStomatolog(rs.getInt("s.idStomatolog"));
            s.setIme(rs.getString("imeS"));
            s.setPrezime(rs.getString("prezimeS"));
            s.setBrTel(rs.getString("brTelS"));
            s.setUsername(rs.getString("usernameS"));
            s.setPassword(rs.getString("passwordS"));
            
            Pacijent p = new Pacijent();
            p.setIdPacijent(rs.getInt("p.idPacijent"));
            p.setIme(rs.getString("imeP"));
            p.setPrezime(rs.getString("prezimeP"));
            p.setBrTel(rs.getString("brTelP"));
            
            this.idRacun = rs.getInt("r.idRacun");
            this.datumIzdavanja = rs.getDate("r.datumIzdavanja").toLocalDate();
            this.ukupnaCijena = rs.getDouble("r.ukupnaCijena");
            this.stomatolog = s;
            this.pacijent = p;
            
        } catch (SQLException ex) {
            Logger.getLogger(Racun.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
     
        return true;
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        StringBuilder sb = new StringBuilder("");
        sb.append(" idRacun = ").append(idRacun);
        return sb.toString();
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        StringBuilder sb = new StringBuilder(" WHERE 1=1 ");
        if(idRacun != 0){
            sb.append("AND idRacun = ").append(idRacun);
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        if (datumOd != null && datumDo != null) {
            sb.append(" AND datumIzdavanja BETWEEN '").append(datumOd.format(formatter))
            .append("' AND '").append(datumDo.format(formatter)).append("'");
        } else if (datumOd != null) {
            sb.append(" AND datumIzdavanja >= '").append(datumOd.format(formatter)).append("'");
        } else if (datumDo != null) {
            sb.append(" AND datumIzdavanja <= '").append(datumDo.format(formatter)).append("'");
        }
        if(ukupnaCijena != 0){
            sb.append("AND ukupnaCijena = ").append(ukupnaCijena);
        }
        if(stomatolog!= null && stomatolog.getIdStomatolog()!=0){
              sb.append(" AND s.idStomatolog = ").append(stomatolog.getIdStomatolog());
         }
         
          if (stomatolog!= null && stomatolog.getIme() != null && !stomatolog.getIme().isEmpty()) {
         sb.append(" AND s.ime LIKE '%").append(stomatolog.getIme()).append("%'");
         }
         
        if (stomatolog!= null && stomatolog.getPrezime() != null && !stomatolog.getPrezime().isEmpty()) {
        sb.append(" AND s.prezime LIKE '%").append(stomatolog.getPrezime()).append("%'");
         }
        
          if(pacijent != null && pacijent.getIdPacijent()!=0){
            sb.append(" AND p.idPacijent = ").append(pacijent.getIdPacijent());
        }
        
         if (pacijent != null && pacijent.getIme() != null && !pacijent.getIme().isEmpty()) {
        sb.append(" AND p.ime LIKE '%").append(pacijent.getIme()).append("%'");
         }
         
          if ( pacijent != null && pacijent.getPrezime() != null && !pacijent.getPrezime().isEmpty()) {
        sb.append(" AND p.prezime LIKE '%").append(pacijent.getPrezime()).append("%'");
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
        return "datumIzdavanja, ukupnaCijena, idStomatolog, idPacijent";
    }

    @Override
    public void postaviID(int ID) {
        setIdRacun(ID);
    }

    @Override
    public String vratiAlijas() {
        return "r";
    }

    @Override
    public String vratiJoin() {
        return "JOIN stomatolog s ON r.idStomatolog = s.idStomatolog " +
               "JOIN pacijent p ON r.idPacijent = p.idPacijent";
    }

    @Override
    public String vratiSelectZaSlozeniSlog() {
        return "r.idRacun, r.datumIzdavanja, r.ukupnaCijena, " +
           "s.idStomatolog, s.ime AS imeS, s.prezime AS prezimeS, s.username AS usernameS, s.brTel AS brTelS, s.password AS passwordS, " +
           "p.idPacijent, p.ime AS imeP, p.prezime AS prezimeP, p.brTel AS brTelP";
    }


    
    
}
