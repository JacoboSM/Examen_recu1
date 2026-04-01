package org;

public abstract class Votante {
    
    private String poblacion;
    private String nombre;
    private Boolean votado;

    public String getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(String poblacion) {
        this.poblacion = poblacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getVotado() {
        return votado;
    }

    public void setVotado(Boolean votado) {
        this.votado = votado;
    }

    public Votante(String poblacion, String nombre) {
    }
    
    public Votante(){
        
        
    }

    public Votante(String nombre) {
    }

    public abstract String votar();

    public static int encuestaSatisfacion() {
        return 0;
    }

}
