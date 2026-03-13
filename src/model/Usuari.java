package model;

public class Usuari {

    private String nomUsuari;
    private String contrasenya;
    private boolean penalitzacions;
    private boolean tePrestec;

    public Usuari(String nomUsuari, String contrasenya, boolean penalitzacions, boolean tePrestec){
        this.nomUsuari = nomUsuari;
        this.contrasenya = contrasenya;
        this.penalitzacions = penalitzacions;
        this.tePrestec = tePrestec;
    }

    public boolean getPenalitzacio(){
        return this.penalitzacions;
    }

    public String getNomUsuari(){
        return this.nomUsuari;
    }

    public String getContrasenya(){
        return this.contrasenya;
    }

    public boolean getTePrestec(){
        return this.tePrestec;
    }

    public void setTePrestec(boolean x){
        this.tePrestec = x;
    }

}
