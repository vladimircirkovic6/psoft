/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

import db.DatabaseBroker;
import domain.Knjiga;
import domain.Pisac;
import domain.Recenzija;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Vladimir
 */
public class Controller {
    
    private DatabaseBroker dbbr;

    public Controller(){
        dbbr = new DatabaseBroker();
    }
    
    public Pisac login (Pisac pisac) throws Exception{
        try {
            dbbr.connect();
        } catch (SQLException ex) {
            throw new Exception("Neuspesno povezivanje na bazu!");
        }
        
        try {
            Pisac dbPisac = dbbr.login(pisac);
            return dbPisac;
        } catch (Exception ex) {
            throw new Exception("Neuspesno prijavljivanje na sistem!");
        } finally{
            dbbr.disconnect();
        }
    }
    
    public List<Knjiga> ucitajKnjige(Pisac pisac) throws Exception{
        try {
            dbbr.connect();
        } catch (SQLException ex) {
            throw new Exception("Neuspesno povezivanje na bazu!");
        }
        
        try {
            List<Knjiga> knjige = dbbr.ucitajKnjige(pisac);
            return knjige;
        } catch (Exception e) {
            throw new Exception("Neuspesno ucitavanje knjiga!");
        } finally {
            dbbr.disconnect();
        }
        
    }
    
    public List<Recenzija> ucitajRecenzije (Knjiga knjiga) throws Exception{
        try {
            dbbr.connect();
        } catch (SQLException ex) {
            throw new Exception("Neuspesno povezivanje sa bazom!");
        }
        
        try {
            List<Recenzija> recenzije = dbbr.ucitajRecenzije(knjiga);
            return recenzije;
        } catch (Exception e) {
            throw new Exception("Neuspesno ucitavanje recenzija!");
        } finally {
            dbbr.disconnect();
        }
        
    }
    
    public void dodajKnjigu(Knjiga knjiga) throws Exception{
        try {
            dbbr.connect();
        } catch (SQLException ex) {
            throw new Exception("Neuspesno povezivanje na bazu!");
        }
        
        try {
            dbbr.dodajKnjigu(knjiga);
        } catch (SQLException ex) {
            throw ex;
        } finally {
            dbbr.disconnect();
        }        
    }
    
    public List<Knjiga> ucitajKnjigeZaRecenziju(Pisac pisac) throws Exception{
        try {
            dbbr.connect();
        } catch (SQLException ex) {
            throw new Exception("Neuspesno povezivanje na bazu!");
        }
        
        try {
            List<Knjiga> knjige = dbbr.ucitajKnjigeZaRecenziju(pisac);
            return knjige;
        } catch (SQLException ex) {
            throw new Exception(ex.getMessage());
        } finally {
            dbbr.disconnect();
        }
        
    }
    
    public void dodajRecenziju(Recenzija recenzija){
        
    }
    
    
    
}