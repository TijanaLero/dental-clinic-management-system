/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablemodels;

import model.Pacijent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lero
 */
public class PacijentTableModel extends AbstractTableModel{
    List <Pacijent> lista = new ArrayList<Pacijent>();

    public PacijentTableModel(List <Pacijent> lista) {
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
        Pacijent p = lista.get(rowIndex);
        switch (columnIndex) {
            case 0: return p.getIdPacijent();
            case 1: return p.getIme();
            case 2: return p.getPrezime();
            case 3: return p.getBrTel();
            case 4: return p.getTipPacijenta().getNazivKategorije();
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
            case 4: return "Tip pacijenta";
            default:
                throw new AssertionError();
        }
    }
    
    
    public void removePacijent(int row){
     lista.remove(row);
     fireTableDataChanged();
 }
 
 public void updatePacijent(int row, Pacijent promenjeniPacijent){
    lista.set(row, promenjeniPacijent);
     fireTableRowsUpdated(row, row);
 }
    
 public Pacijent getPacijent(int row){
     return lista.get(row);
 }
    
}
