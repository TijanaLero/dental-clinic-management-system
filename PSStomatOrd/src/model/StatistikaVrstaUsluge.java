/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author Lero
 */
public class StatistikaVrstaUsluge implements Serializable{
    
    private String nazivUsluge;
    private int brojPacijenata;

    public StatistikaVrstaUsluge() {
    }

    public StatistikaVrstaUsluge(String nazivUsluge, int brojPacijenata) {
        this.nazivUsluge = nazivUsluge;
        this.brojPacijenata = brojPacijenata;
    }

    public String getNazivUsluge() { return nazivUsluge; }
    public void setNazivUsluge(String nazivUsluge) { this.nazivUsluge = nazivUsluge; }
    public int getBrojPacijenata() { return brojPacijenata; }
    public void setBrojPacijenata(int brojPacijenata) { this.brojPacijenata = brojPacijenata; }
    
}
