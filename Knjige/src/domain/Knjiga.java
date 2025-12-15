/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Vladimir
 */
public class Knjiga {

    private Long knjigaID;
    private String naziv;
    private LocalDate datum;
    private Long tiraz;
    private Pisac autor;

    public Knjiga() {
    }

    public Knjiga(String naziv, LocalDate datum, Long tiraz, Pisac autor) {
        this.naziv = naziv;
        this.datum = datum;
        this.tiraz = tiraz;
        this.autor = autor;
    }

    public Knjiga(Long knjigaID, String naziv, LocalDate datum, Long tiraz, Pisac autor) {
        this.knjigaID = knjigaID;
        this.naziv = naziv;
        this.datum = datum;
        this.tiraz = tiraz;
        this.autor = autor;
    }

    public Long getKnjigaID() {
        return knjigaID;
    }

    public void setKnjigaID(Long knjigaID) {
        this.knjigaID = knjigaID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public Long getTiraz() {
        return tiraz;
    }

    public void setTiraz(Long tiraz) {
        this.tiraz = tiraz;
    }

    public Pisac getAutor() {
        return autor;
    }

    public void setAutor(Pisac autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return naziv;
    }
    
    
    
    
    
    
}
