/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author Vladimir
 */
public class Recenzija {

    private Long recenzijaID;
    private Integer ocena;
    private String komentar;
    private Pisac autor;
    private Knjiga knjiga;

    public Recenzija() {
    }

    public Recenzija(Integer ocena, String komentar, Pisac autor, Knjiga knjiga) {
        this.ocena = ocena;
        this.komentar = komentar;
        this.autor = autor;
        this.knjiga = knjiga;
    }

    public Recenzija(Long recenzijaID, Integer ocena, String komentar, Pisac autor, Knjiga knjiga) {
        this.recenzijaID = recenzijaID;
        this.ocena = ocena;
        this.komentar = komentar;
        this.autor = autor;
        this.knjiga = knjiga;
    }

    public Long getRecenzijaID() {
        return recenzijaID;
    }

    public void setRecenzijaID(Long recenzijaID) {
        this.recenzijaID = recenzijaID;
    }

    public Integer getOcena() {
        return ocena;
    }

    public void setOcena(Integer ocena) {
        if (ocena == null || ocena < 5 || ocena > 10){
            throw new IllegalArgumentException("Ocena nije u rangu 5-10!");
        }
        this.ocena = ocena;
    }

    public String getKomentar() {
        return komentar;
    }

    public void setKomentar(String komentar) {
        this.komentar = komentar;
    }

    public Pisac getAutor() {
        return autor;
    }

    public void setAutor(Pisac autor) {
        this.autor = autor;
    }

    public Knjiga getKnjiga() {
        return knjiga;
    }

    public void setKnjiga(Knjiga knjiga) {
        this.knjiga = knjiga;
    }

    @Override
    public String toString() {
        return ocena + " - " + komentar;
    }

    
    
    
    
}
