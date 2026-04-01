package org;

import java.util.*;

public class EleccionesApp {

    static Scanner read = new Scanner(System.in);

    static double[][] matriz = new double[2][4];
    static Collection<Votante> yaHanVotado = new ArrayList<>();
    static int contadorSi = 0;
    static int contadorNo = 0;
    static Map<String, Integer> VotosPorPueblos = new HashMap<>();
    static String poblacion = "";

    static void main(String[] args) {

        System.out.println("**** ELECCIONES APP ****");

        System.out.println("Introduce la poblacion :");

        poblacion = read.nextLine();

        System.out.println("Empieza la votación en " + poblacion + "!!");

        String palabra = "";

        while (!palabra.equals("salir")){

            System.out.println("Introduce el tipo de documento a validar [DNI, NIE] o SALIR para finalizar la votación");

            palabra = read.nextLine();

            if (palabra.toLowerCase().equals("dni")){

                System.out.println("Introduce el numero del DNI que has presentado");

                String dni = read.nextLine();

                if (validar(dni)){

                    System.out.println("bien echo");

                    Nacional provisional = new Nacional(dni);

                    if (verificarEmpadronamiento(provisional)){

                        if (comprobarFraude(provisional)){

                            String veredicto = read.nextLine();

                            while (!veredicto.toLowerCase().equals("si") || !veredicto.toLowerCase().equals("no")){

                                provisional.votar();
                                System.out.println("¿Si o NO a la Guerra? [SI,NO]");

                                veredicto = read.nextLine();

                            }

                            System.out.println("Respuesta registrada. Gracias");
                            yaHanVotado.add(provisional);

                            provisional.setVotado(true);

                            if (veredicto.equals("si")){

                                contadorSi++;

                            }else {

                                contadorNo++;

                            }
                            encuestaSatisfaccion();

                        }else {

                            throw new FraudeException();

                        }

                    }else {



                    }

                }else {

                    System.out.println("El dni no es correcto");

                }

            } else if (palabra.toLowerCase().equals("nie")) {

                System.out.println("Introduce el numero del NIE que has presentado");

                String nie = read.nextLine();

                if (validar(nie)){

                    System.out.println("bien echo");

                    Extranjero provisional = new Extranjero(nie,"Mundo");

                    if (verificarEmpadronamiento(provisional)){


                        if (comprobarFraude(provisional)){



                            String veredicto = "";

                            while (!veredicto.toLowerCase().equals("si") || !veredicto.toLowerCase().equals("no")){

                                provisional.votar();
                                System.out.println("¿Si o NO a la Guerra? [SI,NO]");

                                veredicto = read.nextLine();



                            }



                            System.out.println("Respuesta registrada. Gracias");

                            yaHanVotado.add(provisional);

                            provisional.setVotado(true);

                            if (veredicto.equals("si")){

                                contadorSi++;

                            }else {

                                contadorNo++;

                            }

                            encuestaSatisfaccion();

                        }else {

                            throw new FraudeException();

                        }


                    }else {



                    }

                }else {

                    System.out.println("El nie no es correcto");

                }


            }

        }



    }

    public static boolean validar (String documento){

        if (documento.matches("\\d{8}[A-Z]")){

            return true;

        }else {

            return false;
        }

    }

    public static boolean verificarEmpadronamiento (Votante votante){

        if (Censo.censo.contains(votante)){

            System.out.println("Votante " + votante.getNombre() + " censado correctamente");

            return true;

        }else {

            System.out.println("La persona no está empadronada en " + poblacion );

            return false;

        }

    }

    public static boolean comprobarFraude (Votante votante){

        System.out.println("Comprobando datos...");

        if (yaHanVotado.contains(votante)){

            return false;

        }else {

            System.out.println(votante.getNombre() + " puede votar");

            return true;

        }

    }

    public static void encuestaSatisfaccion(){

        System.out.println("---------------------");
        System.out.println("1 - HORRIBLE");
        System.out.println("2 - MEJORABLE");
        System.out.println("3 - INTUITIVA");
        System.out.println("4 - EXCELENTE");

        System.out.println("Valora tu experiencia");

        int valoracion = read.nextInt();

        System.out.println("Gracias por tu valoración. Nos sirve para mejorar");

        Experiencia experiencia = Experiencia.HORRIBLE;

        switch (valoracion){

            case 1:

                matriz[1][1]++;
               break;

            case 2:


                matriz[1][2]++;
                break;

            case 3:


                matriz[1][3]++;
                break;

            case 4:


                matriz[1][4]++;
                break;

            default:
                System.out.println("No es valido");

        }



    }

    public static void recuento(){

        System.out.println("------------");

        System.out.println("RECUENTO!");
        System.out.println("Votos SI a la Guerra: " + contadorSi );
        System.out.println("Votos NO a la Guerra: " + contadorNo );

        System.out.println("-------------");

        System.out.println("Datos de voto (por poblacion)");

        for (Map.Entry<String,Integer> mapita : VotosPorPueblos.entrySet() ){

            System.out.println();

        }

        System.out.println("Datos de experienci de usuario con la app");

        double total = matriz[1][1] + matriz[1][2] + matriz[1][3] + matriz[1][4];

        System.out.println("- HORRIBLE : " + (matriz[1][1] * 100 ) / total);
        System.out.println("- MEJORABLE : " + (matriz[1][2] * 100 ) / total);
        System.out.println("- INTUITIVA : " + (matriz[1][3] * 100 ) / total);
        System.out.println("- EXCELENTE : " + (matriz[1][4] * 100 ) / total);


    }





}
