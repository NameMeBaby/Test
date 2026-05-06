
import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author studente
 */
public class Studente extends Persona {

    private String scuola;
    private double voti[];

    public Studente() {
        super();
        scuola="";
        for(int i=0;i<5;i++)
            voti[i]=0;
    }

    public Studente(String nome, String cognome, LocalDate data, String scuola, double voti[]) {
        super(nome, cognome, data);
    }

    public double setScuola(String scuola) {
        this.scuola=scuola;

    /**
     *
     * @return
     */
    public String getScuola() {
        return scuola;

    }


}
