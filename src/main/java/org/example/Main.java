package org.example;

import com.sun.jdi.request.StepRequest;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String purpura = "\u001B[35m";
        String azul = "\u001B[34m";
        System.out.println(purpura + "Bienvenido/a a Licorera de Juancho🍷");

        System.out.println(azul + "1. Coctel Bloody Mary --> 38000 🍷");
        System.out.println(azul + "2. Coctel Mimosa --> 25000 🍷");
        System.out.println(azul + "3. Coctel Mojito --> 35000 🍷 ");
        System.out.println(azul + "4. Coctel de Biche --> 24000 🍷 ");
        System.out.println(azul + "5. Coctel de Flores --> 28000 🍷");
        System.out.println(azul + "6. Coctel Cucaracho --> 30000 🍷");
        System.out.println(azul + "7. Coctel Paisa --> 18000 🍷");
        System.out.println(azul + "8. Coctel Refajo Colombiano --> 20000 🍷");
        System.out.println("9. Saliendo del MenuA");


        String amarillo = "\u001B[33m";
        System.out.println(amarillo + "Para nuestra Licorera es importante conocerte");
        String nombreCliente;
        String nombreAcompañante;
        String telefonoCliente;
        Scanner leerTeclado = new Scanner(System.in);

        String rojo = "\u001B[31m";
        System.out.println(rojo + "Cual es su nombre completo 😁");
        nombreCliente = leerTeclado.nextLine();
        System.out.println(rojo + "Cual es el nombre de su acompañante 😁");
        nombreAcompañante = leerTeclado.nextLine();
        System.out.println(rojo + "Cual es su número de telefono 😁");
        telefonoCliente = leerTeclado.nextLine();

        System.out.println("Tus datos recogidos fueron: ");
        System.out.println("Su nombre es: " + nombreCliente);
        System.out.println("Su acompañante es: " + nombreAcompañante);
        System.out.println("Su telefono es :" + telefonoCliente);


        System.out.println("Registrando tu orden : 💸");
        Integer opcionMenu = 100;
        Integer cantidadPedidoCliente;
        Integer cantidadPedidaAcompañante;
        while (opcionMenu != 9) {
            System.out.println("Que coctel de nuestra licoreria quieres");
            opcionMenu = leerTeclado.nextInt();



                if (opcionMenu==1) {
                    System.out.println("Su coctel elegido fue el coctel Bloody Mary 🍸");
                    System.out.println("Cuantos cocteles Bloody Mary quieres en tu pedido");
                    cantidadPedidoCliente=leerTeclado.nextInt();
                    System.out.println("El cliente pidio "+cantidadPedidoCliente) ;

                } else if (opcionMenu==2) {
                    System.out.println("Su coctel elegido fue el coctel Mimosa 🍹");
                    System.out.println("Cuantos cocteles Mimosa quiere en tu pedido tu acompañante ");
                    cantidadPedidaAcompañante=leerTeclado.nextInt();
                    System.out.println("Su acompañante pidio "+cantidadPedidaAcompañante);

                } else {
                }
            }


        }
    }
