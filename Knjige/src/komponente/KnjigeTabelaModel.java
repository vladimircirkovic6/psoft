/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komponente;

import domain.Knjiga;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Vladimir
 */
public class KnjigeTabelaModel extends AbstractTableModel {
    
    private final List<Knjiga> knjige;
    private String[] naziviKolona = {"naziv", "datum", "tiraz"};
    private Class[] klaseKolona = {String.class, LocalDate.class, Long.class};

    public KnjigeTabelaModel(List<Knjiga> uneteKnjige) {
        knjige = uneteKnjige;
    }
    
    
 
    @Override
    public int getRowCount() {
        if (knjige == null){
            return 0;
        } else {
            return knjige.size();
        }
    }

    @Override
    public int getColumnCount() {
        return naziviKolona.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Knjiga knjiga = knjige.get(rowIndex);
        
        System.out.println("Red broj: " + rowIndex + ", kolona broj: " + columnIndex);
        switch (columnIndex) {
            case 0:
                return knjiga.getNaziv();
            case 1:
                return knjiga.getDatum();
            case 2:
                return knjiga.getTiraz();
                
                
            default:
                return "n/a";
        }
    }
    
    @Override
    public String getColumnName(int column){
        return naziviKolona[column];
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex){
        return klaseKolona[columnIndex];
    }
    
    public Knjiga getKnjigaAt(int row){
        return knjige.get(row);
    }
    
}
