package com.example;

import java.util.ArrayList;

public class EJERCICIO7 {
    public void rutina() {

        ArrayList <Cliente> clientes = new ArrayList<>();
        clientes.add(new Cliente("Alejandro Ortiz", 0, 0, 120));
        clientes.add(new Cliente("David Ramirez", 0, 0, 180));
        clientes.add(new Cliente("Fabian Diaz", 0, 0, 30));
        clientes.add(new Cliente("Johan Sebastan", 0, 0, 15));

        for (int i = 0; i <= 3; i++) {
            Cliente cliente = clientes.get(i);
            int tiempoDedicado = cliente.getTiempoDedicado();
            int cardio = tiempoDedicado / 3;
            int pesas = tiempoDedicado / 3;
            int yoga = tiempoDedicado / 3;
            int caloriasCardio = cardio * 10;
            int caloriasPesas = pesas * 8;
            int caloriasYoga = yoga * 5;
            int caloriasTotales = caloriasCardio + caloriasPesas + caloriasYoga;
            cliente.setCalorias(caloriasTotales);

            if (caloriasTotales > 500) {
                cliente.setPuntos(50);
            }
            System.out.println(cliente.getNombre() + " Calorias quemadas: " + caloriasTotales + " puntos ganados: " + cliente.getPuntos());
        }

    }
}
class Cliente {
    private String nombre;
    private int calorias;
    private int puntos;
    private int tiempoDedicado;
    
    public Cliente (String nombre, int calorias, int puntos, int tiempo){
        this.nombre = nombre;
        this.calorias = calorias;
        this.puntos = puntos;
        this.tiempoDedicado = tiempo;
    }
    public String getNombre() {
        return nombre;
    }
    public int getCalorias() {
        return calorias;
    }
    public int getPuntos() {
        return puntos;
    }
    public int getTiempoDedicado() {
        return tiempoDedicado;
    }
    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
    public void setCalorias(int calorias) {
        this.calorias = calorias;
    }
}