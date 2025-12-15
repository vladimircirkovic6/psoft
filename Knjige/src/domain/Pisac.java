/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author Vladimir
 */
public class Pisac {

    private Long pisacID;
    private String email;
    private String korisnicka_sifra;

    public Pisac() {
    }

    public Pisac(String email, String korisnicka_sifra) {
        this.email = email;
        this.korisnicka_sifra = korisnicka_sifra;
    }

    public Pisac(Long pisacID, String email, String korisnicka_sifra) {
        this.pisacID = pisacID;
        this.email = email;
        this.korisnicka_sifra = korisnicka_sifra;
    }

    public Long getPisacID() {
        return pisacID;
    }

    public void setPisacID(Long pisacID) {
        this.pisacID = pisacID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getKorisnicka_sifra() {
        return korisnicka_sifra;
    }

    public void setKorisnicka_sifra(String korisnicka_sifra) {
        this.korisnicka_sifra = korisnicka_sifra;
    }

    @Override
    public String toString() {
        return email;
    }

    
}
