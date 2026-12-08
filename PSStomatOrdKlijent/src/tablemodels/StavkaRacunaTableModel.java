/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import model.StavkaRacuna;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lero
 */
public class StavkaRacunaTableModel extends AbstractTableModel{
    
    List<StavkaRacuna> lista = new ArrayList<StavkaRacuna>();

    public StavkaRacunaTableModel(List<StavkaRacuna> lista) {
        this.lista = lista;
    }

    public List<StavkaRacuna> getLista() {
        return lista;
    }
    
    @Override
    public int getRowCount() {
        if(lista == null) return 0;
        return lista.size();
    } 

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaRacuna sr = lista.get(rowIndex);
        switch(columnIndex){
            case 0: return sr.getRb();
            case 1: return sr.getVrstaUsluge().getNaziv();
            case 2: return sr.getKolicina();
            case 3: return sr.getCijena();
            case 4: return sr.getIznos();
            case 5: return sr.getNapomena();
            default: return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "Redni broj";
            case 1: return "Vrsta usluge";
            case 2: return "Količina";
            case 3: return "Cijena";
            case 4: return "Iznos";
            case 5: return "Napomena";
            default: throw new AssertionError();
        }
    }
 
 public void removeStavkaRacuna(int row){
     lista.remove(row);
     fireTableDataChanged();
 }
 
 public void updateStavkaRacuna(int row, StavkaRacuna promenjenaStavkaRacuna){
     lista.set(row, promenjenaStavkaRacuna);
     fireTableRowsUpdated(row, row);
 }
    
 public StavkaRacuna getStavkaRacuna(int row){
     return lista.get(row);
 }
 
 public void addStavkaRacuna(StavkaRacuna sr) {
        lista.add(sr);
        fireTableDataChanged();
    }
 
 public double ukCijena(){
     double uc = 0;
     for (StavkaRacuna stavkaRacuna : lista) {
         uc += stavkaRacuna.getIznos();
     }
     return uc;
 }
    
}
