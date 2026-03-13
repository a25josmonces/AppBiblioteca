package model;

public class Prestec {

    private Llibre llibre;
    private Usuari usuari;

    public Prestec( Llibre llibre, Usuari usuari){
        this.llibre = llibre;
        this.usuari = usuari;
    }

    public Llibre getLlibre(){
        return this.llibre;
    }

    public Usuari getUsuari(){
        return this.usuari;
    }


}
