/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import db.DbConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.StatistikaPacijent;

/**
 *
 * @author Lero
 */
public class VratiTopPacijente extends OpstaSO<ArrayList<StatistikaPacijent>>{
    
    private static final int PODRAZUMEVANI_BROJ = 5;

    @Override
    protected void precondition(Object param) throws Exception {
        if (param != null && !(param instanceof Integer)) {
            throw new Exception("Parametar mora biti cjelobrojna vrijednost (broj top pacijenata)!");
        }
        if (param != null && (Integer) param <= 0) {
            throw new Exception("Broj top pacijenata mora biti pozitivan!");
        }
    }

    @Override
    protected ArrayList<StatistikaPacijent> executeOperation(Object param) throws Exception {
        int limit = (param != null) ? (Integer) param : PODRAZUMEVANI_BROJ;
        ArrayList<StatistikaPacijent> lista = new ArrayList<>();

        String upit = "SELECT p.ime, p.prezime, COUNT(sr.rb) AS brojUsluga "
                + "FROM stavkaracuna sr "
                + "JOIN racun r ON sr.idRacun = r.idRacun "
                + "JOIN pacijent p ON r.idPacijent = p.idPacijent "
                + "GROUP BY p.idPacijent, p.ime, p.prezime "
                + "ORDER BY brojUsluga DESC "
                + "LIMIT ?";

        Connection konekcija = DbConnectionFactory.getInstance().getConnection();
        try (PreparedStatement ps = konekcija.prepareStatement(upit)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String imePrezime = rs.getString("ime") + " " + rs.getString("prezime");
                    lista.add(new StatistikaPacijent(imePrezime, rs.getInt("brojUsluga")));
                }
            }
        }
        return lista;
    }
}
