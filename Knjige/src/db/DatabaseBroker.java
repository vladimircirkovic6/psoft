/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import domain.Knjiga;
import domain.Pisac;
import domain.Recenzija;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Vladimir
 */
public class DatabaseBroker {
    
    private Connection connection;
    
    public void connect() throws SQLException{
        try {
            String url = "jdbc:mysql://localhost:3306/08122025_2023_0538";
            String user = "root";
            String password = "";
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Konekcija sa bazom podataka uspesna!");
        } catch (SQLException ex) {
            System.getLogger(DatabaseBroker.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            System.out.println("Konekcija sa bazom podataka neuspesna!");
            throw ex;
        }
    }
    
    public void disconnect() throws SQLException {
        try {
            if (connection != null && !connection.isClosed()){
                connection.close();
            }
            System.out.println("Konekcija sa bazom uspesno prekinuta!");
        } catch (SQLException ex) {
            System.getLogger(DatabaseBroker.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            System.out.println("GRESKA! Konekcija sa bazom neuspesno prekinuta!");
            throw ex;
        }
    }
    
    public Pisac login(Pisac pisac) throws Exception{
        try {
            String query = "SELECT pisacID, email, korisnicka_sifra FROM pisac WHERE email = ? AND korisnicka_sifra = ?";
            System.out.println("UPIT: " + query);
            
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, pisac.getEmail());
            statement.setString(2, pisac.getKorisnicka_sifra());
            ResultSet rs = statement.executeQuery();
            
            if (rs.next()){
                pisac.setPisacID(rs.getLong("pisacID"));
                pisac.setEmail(rs.getString("email"));
            } else {
                throw new Exception("Ne postoji korisnik sa tim kredencijalima!");
            }
            
            rs.close();
            statement.close();
            System.out.println("Uspesno ucitan pisac iz baze!");
            return pisac;
        } catch (SQLException ex) {
            System.getLogger(DatabaseBroker.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            throw ex;
        }
    }
    
    public List<Knjiga> ucitajKnjige(Pisac pisac) throws SQLException{
        try {
            List<Knjiga> knjige = new ArrayList<>();
            String query = "SELECT knjigaID, naziv, datum, tiraz, autor FROM knjiga WHERE autor = ?";
            System.out.println("UPIT: " + query);
            
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setLong(1, pisac.getPisacID());
            ResultSet rs = statement.executeQuery();
            
            while (rs.next()){
                Knjiga knjiga = new Knjiga();
                knjiga.setKnjigaID(rs.getLong("knjigaID"));
                knjiga.setNaziv(rs.getString("naziv"));
                knjiga.setDatum(rs.getDate("datum").toLocalDate());
                knjiga.setTiraz(rs.getLong("tiraz"));
                knjiga.setAutor(pisac);
                knjige.add(knjiga);
            }
            rs.close();
            statement.close();
            System.out.println("UCITANE KNJIGE!");
            return knjige;
        } catch (SQLException ex) {
            System.out.println("Neuspesno ucitavanje knjiga!");
            throw ex;
        }
        
    }
    
    
    public List<Recenzija> ucitajRecenzije(Knjiga knjiga){
        try {
            List<Recenzija> recenzije = new ArrayList<>();
            String query = "SELECT r.recenzijaID, r.ocena, r.komentar, " +
                            "p.email, k.naziv " +
                            "FROM recenzija r " +
                            "JOIN pisac p ON r.autor = p.pisacID " +
                            "JOIN knjiga k ON r.knjiga = k.knjigaID " +
                            "WHERE r.knjiga = ?";

            System.out.println("UPIT: " + query);
            
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setLong(1, knjiga.getKnjigaID());
            ResultSet rs = statement.executeQuery();
            
            while (rs.next()) {
                Pisac autorKomentara = new Pisac();
                autorKomentara.setEmail(rs.getString("p.email"));

                Knjiga posmatranaKnjiga = new Knjiga();
                posmatranaKnjiga.setNaziv(rs.getString("k.naziv"));

                Recenzija r = new Recenzija();
                r.setRecenzijaID(rs.getLong("recenzijaID"));
                r.setOcena(rs.getInt("ocena"));
                r.setKomentar(rs.getString("komentar"));
                r.setAutor(autorKomentara);
                r.setKnjiga(posmatranaKnjiga);

                recenzije.add(r);
            }
            
            rs.close();
            statement.close();
            System.out.println("UCITANE RECENZIJE!");
            return recenzije;
        } catch (SQLException ex) {
            System.out.println("Neuspesno ucitavanje recenzija!");
        }
        
        return null;
    }
    
    public void dodajKnjigu (Knjiga knjiga) throws SQLException {
        
        try {
            String query = "INSERT INTO knjiga (naziv, datum, tiraz, autor) VALUES (?,?,?,?)";
            System.out.println("UPIT: " + query);
            PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            
            statement.setString(1, knjiga.getNaziv());
            statement.setDate(2, Date.valueOf(knjiga.getDatum()));
            statement.setLong(3, knjiga.getTiraz());
            statement.setLong(4, knjiga.getAutor().getPisacID());
            
            int result = statement.executeUpdate();
            System.out.println(result + " red(ova) dodato!");
            
            ResultSet rsID = statement.getGeneratedKeys();
            if (rsID.next()){
                knjiga.setKnjigaID(rsID.getLong(1));
            }
            rsID.close();
            statement.close();
            
            System.out.println("Generisani PK: " + knjiga.getKnjigaID());
        } catch (SQLException ex) {
            throw ex;
        }
    }
    
    public List<Knjiga> ucitajKnjigeZaRecenziju(Pisac pisac) throws SQLException {
        try {
            List<Knjiga> knjige = new ArrayList<>();
            String query = "SELECT knjigaID, naziv, datum, tiraz, autor FROM knjiga WHERE autor != ?";
            System.out.println("UPIT: " + query);
            
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setLong(1, pisac.getPisacID());
            ResultSet rs = statement.executeQuery();
            
            while(rs.next()){
                Knjiga knjiga = new Knjiga();
                knjiga.setKnjigaID(rs.getLong("knjigaID"));
                knjiga.setNaziv(rs.getString("naziv"));
                knjiga.setDatum(rs.getDate("datum").toLocalDate());
                knjiga.setTiraz(rs.getLong("tiraz"));
                knjiga.setAutor(pisac);
                knjige.add(knjiga);
            }
            
            rs.close();
            statement.close();
            System.out.println("UCITANE KNJIGE DRUGIH AUTORA!");
            return knjige;
        } catch (SQLException ex) {
            System.out.println("Neuspesno ucitavanje knjiga!");
            throw ex;
        }
        
}
    
    /*public void dodajRecenziju(Recenzija recenzija){
        try {
            String query = "INSERT INTO recenzija (ocena, komentar, autor, knjiga) VALUES (?,?,?,?)";
            System.out.println("UPIT: " + query);
            PreparedStatement statement = connection.prepareStatement(query);
            
            statement.setString(1, knjiga.getNaziv());
            statement.setDate(2, Date.valueOf(knjiga.getDatum()));
            statement.setLong(3, knjiga.getTiraz());
            statement.setLong(4, knjiga.getAutor().getPisacID());
            
            int result = statement.executeUpdate();
            System.out.println(result + " red(ova) dodato!");
            
            ResultSet rsID = statement.getGeneratedKeys();
            if (rsID.next()){
                knjiga.setKnjigaID(rsID.getLong(1));
            }
            rsID.close();
            statement.close();
            
            System.out.println("Generisani PK: " + knjiga.getKnjigaID());
        } catch (SQLException ex) {
            throw ex;
        }
    }*/
    
}
