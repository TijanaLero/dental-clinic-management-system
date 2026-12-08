/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import model.Specijalizacija;

/**
 *
 * @author Lero
 */
public class PretraziSpecijalizacija extends OpstaSO<Specijalizacija>{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param == null || !(param instanceof Specijalizacija)){
            throw new Exception("Parametri nisu validni!");
        }
    }

    @Override
    protected Specijalizacija executeOperation(Object param) throws Exception {       
        return (Specijalizacija) dbr.vratiSlog((Specijalizacija)param);
    }
}
