/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import java.time.format.DateTimeFormatter;
import model.Racun;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lero
 */
public class RacunTableModel extends AbstractTableModel{
    
    List<Racun> lista = new ArrayList<Racun>();

    public RacunTableModel(List<Racun> lista) {
        this.lista = lista;
    }
    
    
    @Override
    public int getRowCount() {
        if(lista == null) return 0;
        return lista.size();
    } 

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Racun r = lista.get(rowIndex);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        switch(columnIndex){
            case 0: return r.getIdRacun();
            case 1: return r.getDatumIzdavanja().format(formatter);
            case 2: return r.getUkupnaCijena();
            case 3: return r.getStomatolog().getIme()+" "+r.getStomatolog().getPrezime();
            case 4: return r.getPacijent().getIme()+" "+r.getPacijent().getPrezime();
            default: return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "ID";
            case 1: return "Datum izdavanja";
            case 2: return "Ukupna cijena";
            case 3: return "Stomatolog";
            case 4: return "Pacijent";
            default: throw new AssertionError();
        }
    }
 
 public void removeRacun(int row){
     lista.remove(row);
     fireTableDataChanged();
 }
 
 public void updateRacun(int row, Racun promenjenRacun){
     lista.set(row, promenjenRacun);
     fireTableRowsUpdated(row, row);
 }
    
 public Racun getRacun(int row){
     return lista.get(row);
 }
    
}
