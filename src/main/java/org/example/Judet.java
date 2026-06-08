package org.example;

public class Judet implements Comparable<Judet>{
    private String cod;
    private String nume;
    private String regiune;
    private int nrLocuitori;
    private int Suprafata;
    public Judet(String cod, String nume, String regiune, int nrLocuitori, int Suprafata) {
        this.cod=cod;
        this.nume=nume;
        this.regiune=regiune;
        this.nrLocuitori=nrLocuitori;
        this.Suprafata=Suprafata;
    }
    public String getCod() {
        return cod;
    }
    public void setCod(String cod) {
        this.cod = cod;
    }
    public String getNume() {
        return nume;

    }
    public void setNume(String nume) {
        this.nume = nume;
    }
    public String getRegiune() {
        return regiune;
    }
    public void setRegiune(String regiune) {
        this.regiune = regiune;
    }
    public int getNrLocuitori() {
        return nrLocuitori;
    }
    public void setNrLocuitori(int nrLocuitori) {
        if(nrLocuitori<0){throw new IllegalArgumentException("Populatia trebuie sa fie un numar pozitiv");}
        this.nrLocuitori = nrLocuitori;
    }
    public int getSuprafata() {
        return Suprafata;
    }
    public void setSuprafata(int Suprafata) {
        if(Suprafata<=0){
            throw new IllegalArgumentException("Suprafata trebuie sa fie mai mare decat 0");
        }
        this.Suprafata = Suprafata;
    }
    @Override
    public String toString() {
        return this.getCod()+" "+this.getNume()+" "+this.getRegiune()+" "+this.getNrLocuitori()+" "+this.getSuprafata();
    }
    @Override
    public int compareTo(Judet o) {
        if(this.getSuprafata()<=0){
           throw new  IllegalArgumentException("Suprafata trebuie sa fie mai mare decat 0");
        }
        return (this.getNrLocuitori()/this.getSuprafata())-(o.getNrLocuitori()/o.getSuprafata());
    }
}
