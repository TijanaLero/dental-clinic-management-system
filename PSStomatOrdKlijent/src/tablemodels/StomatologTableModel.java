/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import model.Stomatolog;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lero
 */
public class StomatologTableModel extends AbstractTableModel{
    List <Stomatolog> lista = new ArrayList<Stomatolog>();

    public StomatologTableModel(List <Stomatolog> lista) {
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
        Stomatolog s = lista.get(rowIndex);
        switch (columnIndex) {
            case 0: return s.getIdStomatolog();
            case 1: return s.getIme();
            case 2: return s.getPrezime();
            case 3: return s.getBrTel();
            case 4: return s.getUsername();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        switch(column){
            case 0: return "ID";
            case 1: return "Ime";
            case 2: return "Prezime";
            case 3: return "Telefon";
            case 4: return "Username";
            default:
                throw new AssertionError();
        }
    }
    
    
    public void removeStomatolog(int row){
     lista.remove(row);
     fireTableDataChanged();
 }
 
 public void updateStomatolog(int row, Stomatolog promenjeniStomatolog){
    lista.set(row, promenjeniStomatolog);
     fireTableRowsUpdated(row, row);
 }
    
 public Stomatolog getStomatolog(int row){
     return lista.get(row);
 }
    
}
