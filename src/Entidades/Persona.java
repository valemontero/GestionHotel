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
public abstract class Persona {
    private String nombre;
    private String dni;
    private ArrayList<String> notificaciones;
    
    public Persona(){
        this.notificaciones = new ArrayList<>();
    }
    
    public Persona(String nombre, String dni){
        this();
        this.nombre = nombre;
        this.dni = dni;
    }
    
    public abstract void notificar(String notificacion);

    public String getNombre() {
        return this.nombre;
    }

    public String getDni() {
        return this.dni;
    }

    public ArrayList<String> getNotificaciones() {
        return new ArrayList<String>(this.notificaciones); // buena práctica, hacer una copia de la lista para retornarla
    }
    
    protected void agregarNotificacion(String mensaje){
        this.notificaciones.add(mensaje);
    }
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Persona -");
        sb.append("Nombre: ").append(this.nombre);
        sb.append("DNI: ").append(this.dni);
        
        for(String item: notificaciones){
            sb.append("Notificacion: ").append(item);
        }
        return sb.toString();
    }
}
