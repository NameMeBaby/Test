/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author studente
 */
import java.time.LocalDate;

public class Persona {

    protected String nome, cognome;
    protected LocalDate data;

    public Persona() {
        nome = "";
        cognome = "";
        data = null;
    }

    public Persona(String nome, String cognome, LocalDate data) {
        this.nome = nome;
        this.cognome = cognome;
        this.data = data;
    }

    public Persona(Persona p) {
        nome = p.nome;
        cognome = p.cognome;
        data = p.data;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public LocalDate getData() {
        return data;
    }

    public int CalcolaEta() {
        return LocalDate.now().getYear() - data.getYear();
    }
}
