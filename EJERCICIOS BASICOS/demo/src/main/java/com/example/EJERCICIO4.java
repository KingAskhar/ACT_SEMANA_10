package com.example;

public class EJERCICIO4 {

    public void viaje() {

        int tomarBus = 20;
        int tomarMetro = 15;
        int tiempoCaminando = 10;
        boolean trafico = true;
        boolean lluvia = true;
        double nuevoTiempoBus = tomarBus;
        double nuevoTiempoCaminando = tiempoCaminando;

        if (trafico) {
            nuevoTiempoBus = tomarBus * 1.5;
        }
        if (lluvia) {
            nuevoTiempoCaminando = tiempoCaminando * 2;
        }
        double totalViaje = nuevoTiempoBus + tomarMetro + nuevoTiempoCaminando;

        System.out.println("------CALCULAR TIEMPO DE VIAJE-----");
        System.out.println("Condiciones del dia");
        System.out.println("¿El trafico esta pesado? " + (trafico ? "SÍ" : "NO"));
        System.out.println("¿Esta lloviendo? " + (lluvia ? "SÍ" : "NO"));
        System.out.println("Tiempo estimado de viaje");
        System.out.println("En bus toma " + nuevoTiempoBus + " Minutos.");
        System.out.println("En el metro " + tomarMetro + " Minutos.");
        System.out.println("Caminando nos demoramos " + nuevoTiempoCaminando + " Minutos.");
        System.out.println("El tiempo total del viaje es " + totalViaje + " Minutos");

        if (totalViaje >= 60) {
            int horas = (int) (totalViaje / 60);
            int minutos = (int) (totalViaje % 60);
            System.out.println("Equivale a: " + horas + " hora(s) y " + minutos + " minuto(s)");
        }
    }
}
