/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.util.ArrayList;

/**
 *
 * @author Moony
 */
public class Recepcionista extends Persona{
    private String legajo;
    public Recepcionista(String nombre, String dni, String legajo) {
        super(nombre, dni);
        this.legajo = legajo;
    }
    public String getLegajo(){
        return this.legajo;
    }
    
    public void confirmarReserva(Reserva reserva, Hotel hotel){
        
    }
    
    @Override
    public void notificar(String notificacion){
        String mensaje = "Legajo Nro: "+ this.legajo + "- Sr, " + super.getNombre() + " : " + notificacion;
        super.agregarNotificacion(mensaje);
    }
}
