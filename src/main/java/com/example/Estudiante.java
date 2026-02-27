package com.example;

public class Estudiante {
    // Atributos
    private String nombre;
    private int edad;
    private Double promedio;

    // Constructores
    public Estudiante() {
        nombre = "Desconocido";
        edad = 0;
        promedio = 0.0;
    }
    public Estudiante(String nombre, int edad, Double promedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("La edad no puede ser negativa.");
        }
    }
    public Double getPromedio() {
        return promedio;
    }
    public void setPromedio(Double promedio) {
        this.promedio = promedio;
    }

    public boolean haAprobado() {
        return promedio >= 3.0;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Promedio: " + promedio);
        System.out.println(promedio >= 3.0 ? "Aprobado" : "Reprobado");
    }


    

}