package model;

public class Llibre {

    private String titol;
    private String autor;
    private String categoria;
    private boolean dispo;

    public Llibre(String titol, String autor, String categoria, boolean dispo){
        this.titol = titol;
        this.autor = autor;
        this.categoria = categoria;
        this.dispo = dispo;
    }

    public String getTitol(){
        return this.titol;
    }
    public String getAutor(){
        return this.autor;
    }
    public String getCategoria(){
        return this.categoria;
    }
    public boolean getDispo(){
        return this.dispo;
    }
    public void setDispo(boolean x){
        this.dispo=x;
    }
}
