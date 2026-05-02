/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.estructurashilo.examen_final_estructura_de_datos;

import java.time.LocalDateTime;

/**
 *
 * @author ferlo
 */
public class Vuelos {
    
    public String codigoVuelo;
    public String RutaOrigen;
    public String RutaDestino;
    public LocalDateTime Llegada;
    public int ocupacion;
    
    

    public Vuelos(String codigoVuelo, String RutaOrigen, String RutaDestino, LocalDateTime Llegada, int ocupacion) {
        this.codigoVuelo = codigoVuelo;
        this.RutaOrigen = RutaOrigen;
        this.RutaDestino = RutaDestino;
        this.Llegada = Llegada;
        this.ocupacion = ocupacion;
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public void setCodigoVuelo(String codigoVuelo) {
        this.codigoVuelo = codigoVuelo;
    }

    public String getRutaOrigen() {
        return RutaOrigen;
    }

    public void setRutaOrigen(String RutaOrigen) {
        this.RutaOrigen = RutaOrigen;
    }

    public String getRutaDestino() {
        return RutaDestino;
    }

    public void setRutaDestino(String RutaDestino) {
        this.RutaDestino = RutaDestino;
    }

    public LocalDateTime getLlegada() {
        return Llegada;
    }

    public void setLlegada(LocalDateTime Llegada) {
        this.Llegada = Llegada;
    }

    public int getOcupacion() {
        return ocupacion;
    }

    public void setOcupacion(int ocupacion) {
        this.ocupacion = ocupacion;
    }
    
    
    
}
