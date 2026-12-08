/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import model.Specijalizacija;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lero
 */
public class SpecijalizacijaTableModel extends AbstractTableModel{
    
     List<Specijalizacija> lista= new ArrayList<Specijalizacija>();

    public SpecijalizacijaTableModel(List<Specijalizacija> lista) {
        this.lista = lista;
    }
     
    @Override
    public int getRowCount() {
        if(lista == null) return 0;
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return 2;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Specijalizacija s = lista.get(rowIndex);
        switch(columnIndex){
            case 0: return s.getIdSpecijalizacija();
            case 1: return s.getNaziv();
            default: return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
            switch(column){
            case 0: return "ID";
            case 1: return "Naziv";
            default: throw new AssertionError();
        }
    }
    
     public void removeSpecijalizacija(int row){
     lista.remove(row);
     fireTableDataChanged();
 }
 
 public void updateSpecijalizacija(int row, Specijalizacija promenjenaSpecijalizacija){
    lista.set(row, promenjenaSpecijalizacija);
     fireTableRowsUpdated(row, row);
 }
    
  public Specijalizacija getSpecijalizacija(int row){
     return lista.get(row);
 }
  
  
}
