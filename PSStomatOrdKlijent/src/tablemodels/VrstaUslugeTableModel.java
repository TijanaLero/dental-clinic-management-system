/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import model.VrstaUsluge;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lero
 */
public class VrstaUslugeTableModel extends AbstractTableModel{
    
    List<VrstaUsluge> vrsteUsluge = new ArrayList<VrstaUsluge>();

    public VrstaUslugeTableModel(List<VrstaUsluge> vrsteUsluge) {
        this.vrsteUsluge = vrsteUsluge;
    }
    
    
    @Override
    public int getRowCount() {
        if(vrsteUsluge == null) return 0;
        return vrsteUsluge.size();
    } 

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        VrstaUsluge vu = vrsteUsluge.get(rowIndex);
        switch(columnIndex){
            case 0: return vu.getIdVrstaUsluge();
            case 1: return vu.getNaziv();
            case 2: return vu.getOpis();
            case 3: return vu.getCijena();
            default: return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "ID";
            case 1: return "Naziv";
            case 2: return "Opis";
            case 3: return "Cijena";
            default: throw new AssertionError();
        }
    }
 
 public void removeVrstaUsluge(int row){
     vrsteUsluge.remove(row);
     fireTableDataChanged();
 }
 
 public void updateVrstaUsluge(int row, VrstaUsluge promenjenaVrstaUsluge){
     vrsteUsluge.set(row, promenjenaVrstaUsluge);
     fireTableRowsUpdated(row, row);
 }
    
 public VrstaUsluge getVrstaUsluge(int row){
     return vrsteUsluge.get(row);
 }
    
}
