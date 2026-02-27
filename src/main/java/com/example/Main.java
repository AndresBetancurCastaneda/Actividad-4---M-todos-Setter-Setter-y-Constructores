package com.example;

public class Main {
    public static void main(String[] args) {

        // Crear objetos de la clase Libro utilizando los diferentes constructores
        Libro libro1 = new Libro();
        libro1.mostrarDetalles();
        Libro libro2 = new Libro("El Quijote", "Miguel de Cervantes");
        libro2.mostrarDetalles();
        Libro libro3 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 345);
        libro3.mostrarDetalles();

        // Crear un objeto de la clase CuentaBancaria
        CuentaBancaria cuenta = new CuentaBancaria("Andres Betancur", 500);
        cuenta.depositar(200);
        System.out.println("Saldo después del depósito: " + cuenta.getSaldo());
        System.out.println(cuenta.getSaldo());
        System.out.println("Intentando retirar 1000...");
        cuenta.retirar(1000);

        // Crear un objeto de la clase Estudiante
        Estudiante estudiante = new Estudiante("Andres Betancur", 19, 3.7);
        estudiante.mostrarInfo();
        System.out.println("¿Ha aprobado? " + estudiante.haAprobado());
        
        
    }

}