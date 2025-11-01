package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class EJERCICIO5 {
    ArrayList <Vuelo> vuelos = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    
    public EJERCICIO5() {
        vuelos.add(new Vuelo("retrasado","vuelo01", 25));
        vuelos.add(new Vuelo("a tiempo","vuelo02", 1));
        vuelos.add(new Vuelo("cancelado","vuelo03", 50));
        vuelos.add(new Vuelo("a tiempo","vuelo04", 0));
        vuelos.add(new Vuelo("retrasado","vuelo05", 20));
    }
    public Void clima() {
        System.out.println("¿Cual es el estado del clima? 1. Bueno - 2. Malo");
        int estadoClima = scanner.nextInt();
        if (estadoClima == 1) {
            System.out.println("No hay retrasos en los vuelos");
        } else {
            System.out.println("El vuelo tendra un retraso de 30min");
            for (int i = 0; i < 5; i++) {
                Vuelo vuelo = vuelos.get(i);
                vuelo.sumarTiempo(30 + vuelo.getTiempo());
                System.out.println("Vuelo " + vuelo.getIdentificador() + " tiene un retraso de " + vuelo.getTiempo());
            }
        }
        return null;
    }
}
class Vuelo{
    private String estado;
    private String identificador;
    private double tiempo;

    public Vuelo (String estado, String identificador, double tiempo) {
        this.estado = estado;
        this.tiempo = tiempo;
        this.identificador = identificador;

    }
    public String getEstado() {
        return estado;
    }
    public double getTiempo() {
        return tiempo;
    }
    public String getIdentificador() {
        return identificador;
    }
    public void sumarTiempo(double tiempoNuevo) {
        this.tiempo = tiempoNuevo;
    }
}