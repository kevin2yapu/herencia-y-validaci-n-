/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.time.LocalDate;


/**
 *
 * @author KEVIN
 */
public class Pasajero extends Persona {
    private String clasificacionViajero;
    private String metodoPago;

    public Pasajero(String clasificacionViajero, String metodoPago, String cedula, String nombres, LocalDate fechaNacimiento) {
        super(cedula, nombres, fechaNacimiento);
        this.clasificacionViajero = clasificacionViajero;
        this.metodoPago = metodoPago;
    }

    public String getClasificacionViajero() {
        return clasificacionViajero;
    }

    public void setClasificacionViajero(String clasificacionViajero) {
        this.clasificacionViajero = clasificacionViajero;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
    
    
    
}
