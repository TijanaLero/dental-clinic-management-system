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
public class StatistikaPacijent implements Serializable{
    
    private String imePrezime;
    private int brojUsluga;

    public StatistikaPacijent() {
    }

    public StatistikaPacijent(String imePrezime, int brojUsluga) {
        this.imePrezime = imePrezime;
        this.brojUsluga = brojUsluga;
    }

    public String getImePrezime() { return imePrezime; }
    public void setImePrezime(String imePrezime) { this.imePrezime = imePrezime; }
    public int getBrojUsluga() { return brojUsluga; }
    public void setBrojUsluga(int brojUsluga) { this.brojUsluga = brojUsluga; }
    
}
