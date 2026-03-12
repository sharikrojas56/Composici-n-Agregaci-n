/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empresaeventos;

import java.time.LocalDate;

/**
 *
 * @author user
 */
public class ClienteResponsable {
	private String Nombre;
        private byte Telefono;
	private String Correo;

    public ClienteResponsable(String Nombre, byte Telefono, String Correo) {
        this.Nombre = Nombre;
        this.Telefono = Telefono;
        this.Correo = Correo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public byte getTelefono() {
        return Telefono;
    }

    public void setTelefono(byte Telefono) {
        this.Telefono = Telefono;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }
          
}
