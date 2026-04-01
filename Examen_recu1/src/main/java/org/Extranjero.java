package org;

public class Extranjero extends Votante {

    private String nie;
    private String pais;

    public String getNie() {
        return nie;
    }

    public void setNie(String nie) {
        this.nie = nie;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public Extranjero (String poblacion, String nombre, String nie, String pais){

        super(nombre);


    }

    public Extranjero(String nie, String pais){



    }

    @Override
    public String votar() {
        return "Votante Extranjero con nie " + getNie() + " realizando voto...";
    }

}
