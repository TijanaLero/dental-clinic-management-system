/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import db.DbConnectionFactory;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import model.StatistikaVrstaUsluge;

/**
 *
 * @author Lero
 */
public class VratiStatistikuUslugaPoMesecu extends OpstaSO<ArrayList<StatistikaVrstaUsluge>>{
    
    @Override
    protected void precondition(Object param) throws Exception {
    }

    @Override
    protected ArrayList<StatistikaVrstaUsluge> executeOperation(Object param) throws Exception {
        ArrayList<StatistikaVrstaUsluge> lista = new ArrayList<>();

        LocalDate danas = LocalDate.now();
        LocalDate pocetakPrethodnogMeseca = danas.minusMonths(1).withDayOfMonth(1);
        LocalDate pocetakOvogMeseca = danas.withDayOfMonth(1);

        String upit = "SELECT vu.naziv AS nazivUsluge, COUNT(DISTINCT r.idPacijent) AS brojPacijenata "
                + "FROM stavkaracuna sr "
                + "JOIN vrstausluge vu ON sr.idVrstaUsluge = vu.idVrstaUsluge "
                + "JOIN racun r ON sr.idRacun = r.idRacun "
                + "WHERE r.datumIzdavanja >= ? AND r.datumIzdavanja < ? "
                + "GROUP BY vu.idVrstaUsluge, vu.naziv "
                + "ORDER BY brojPacijenata DESC";

        Connection konekcija = DbConnectionFactory.getInstance().getConnection();
        try (PreparedStatement ps = konekcija.prepareStatement(upit)) {
            ps.setDate(1, Date.valueOf(pocetakPrethodnogMeseca));
            ps.setDate(2, Date.valueOf(pocetakOvogMeseca));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new StatistikaVrstaUsluge(rs.getString("nazivUsluge"), rs.getInt("brojPacijenata")));
                }
            }
        }
        return lista;
    }
    
}
