package org;

public class Nacional extends Votante {

    private String dni;

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Nacional (String poblacion, String nombre, String dni){

        super(poblacion,nombre);

        this.dni = dni;

    }

    public Nacional (String dni){

        this.dni = dni;

    }


    @Override
    public String votar() {
        return "Votante nacional con DNI " + getDni() + "realizando voto";
    }
}
