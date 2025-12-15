/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komponente;

import domain.Knjiga;
import domain.Pisac;
import domain.Recenzija;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Vladimir
 */
public class RecenzijeTabelaModel extends AbstractTableModel {
    
    private final List<Recenzija> recenzije;
    private String[] naziviKolona = {"ocena", "komentar", "autor komentara", "naziv knjige"};
    private Class[] klaseKolona = {Long.class, String.class, Pisac.class, Knjiga.class};
    
    public RecenzijeTabelaModel(List<Recenzija> uneteRecenzije){
        recenzije = uneteRecenzije;
    }
    
    @Override
    public int getRowCount() {
        if (recenzije == null){
            return 0;
        } else {
            return recenzije.size();
        }
    }

    @Override
    public int getColumnCount() {
        return naziviKolona.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Recenzija recenzija = recenzije.get(rowIndex);
        
        System.out.println("Red broj: " + rowIndex + ", kolona broj: " + columnIndex);
        switch (columnIndex) {
            case 0:
                return recenzija.getOcena();
            case 1:
                return recenzija.getKomentar();
            case 2:
                return recenzija.getAutor();
            case 3:
                return recenzija.getKnjiga();
                
            default:
                return "n/a";
        }
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return klaseKolona[columnIndex]; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public String getColumnName(int column) {
        return naziviKolona[column]; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
    
}
