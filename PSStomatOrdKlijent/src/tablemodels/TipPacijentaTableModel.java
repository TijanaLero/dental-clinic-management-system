/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import model.TipPacijenta;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lero
 */
public class TipPacijentaTableModel extends AbstractTableModel{
    
     List<TipPacijenta> lista= new ArrayList<TipPacijenta>();

    public TipPacijentaTableModel(List<TipPacijenta> lista) {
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
        TipPacijenta tp = lista.get(rowIndex);
        switch(columnIndex){
            case 0: return tp.getIdTipPacijenta();
            case 1: return tp.getNazivKategorije();
            default: return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
            switch(column){
            case 0: return "ID";
            case 1: return "Naziv kategorije";
            default: throw new AssertionError();
        }
    }
    
     public void removeTipPacijenta(int row){
     lista.remove(row);
     fireTableDataChanged();
 }
 
 public void updateTipPacijenta(int row, TipPacijenta promenjenTipPacijenta){
    lista.set(row, promenjenTipPacijenta);
     fireTableRowsUpdated(row, row);
 }
    
  public TipPacijenta getTipPacijenta(int row){
     return lista.get(row);
 }
  
  
}
