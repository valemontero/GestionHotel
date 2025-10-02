/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Moony
 */
public class Cliente extends Persona{
    private String mail;
    private ArrayList<Reserva> reservas;
    
    public Cliente(String nombre, String dni, String email){
        super(nombre, dni);
        this.mail = email;
        this.reservas = new ArrayList<>();
    };

    public String getMail() {
        return this.mail;
    }

    public ArrayList<Reserva> getReservas() {
        return new ArrayList<Reserva>(this.reservas);
    }
    
    public void realizarReserva(Hotel hotel, Habitacion habitacion, LocalDate inicio, LocalDate fin){
        
    }
    
    @Override
    public void notificar(String notificacion){
        String mensaje = this.mail + "- Señor, " + super.getNombre() + " : " + notificacion;
        super.agregarNotificacion(mensaje);
    }
}
