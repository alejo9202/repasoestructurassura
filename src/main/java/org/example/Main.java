package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Comienza aca: ");

         //diseñar un algoritmo que permita el ingreso
        //de un usuario con correo y contraseña
        //se permitiran 3 intentos antes de bloquerarlo

        // ENTRADAS DEL ALGORITMO 1
        Scanner leerTeclado=new Scanner(System.in);
        String colorNegro="\u001B[30m";
        String colorRojo="\u001B[31m";
        String colorVerde="\u001B[32m";
        String colorAmarillo="\u001B[33m";
        String colorAzul="\u001B[34m";
        String colorMorado="\u001B[35m";
        String colorblanco="\u001B[36m";

        String correoDigitadoUsuario;
        String contraseñaDigitadaUsuario;
        String correoGuardadoBaseDatos="ag92@gmail.com";
        String contraseñaGuardadaBaseDatos="soy el mejor";
        





        //PROCESO
        System.out.println(colorMorado+"************************");
        System.out.println("GESTOR APP by AG 2025 🐱‍👤");
        System.out.println("************************");





        //diseñar un algorirtmo que permirta un menu de opciones
        //el ussuario se autentico con exito, el menur sera el siguiente:
        //1. regisrtar venta
        //2. mostrar ventas del dia
        //3. salir
        //nota: una venta se considera en el sistema como una variable
        //con los siguientres datos
        //id-->entrero
        //fecha-->cadena
        //descripcion-->cadena
        //lista de producto-->lista
        //total-->doble

        //NOTA2: un producto tiene:
        //id
        //precioUnitario
        //fotografia
        //cantidad
    }
}