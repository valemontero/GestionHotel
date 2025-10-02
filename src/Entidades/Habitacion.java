/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author Moony
 */
public class Habitacion {
    private int numero;
    private TipoHabitacion tipo;
    private double precioPorNoche;

    public Habitacion(int numero, TipoHabitacion tipo, double precioPorNoche) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioPorNoche = precioPorNoche;
    }

    public int getNumero() {
        return numero;
    }

    public TipoHabitacion getTipo() {
        return tipo;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }
   
    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        } else if (obj == null || this.getClass() != obj.getClass()){
            return false;
        }
        Habitacion habitacion = (Habitacion) obj;
        
        return this.tipo == habitacion.tipo && this.numero == habitacion.numero;
    }

    @Override
    public String toString() {
        return "Habitacion{" + "numero=" + numero + ", tipo=" + tipo + ", precioPorNoche=" + precioPorNoche + '}';
    }

}
