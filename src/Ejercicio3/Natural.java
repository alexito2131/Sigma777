
package Ejercicio3;

import java.time.LocalDate;

public class Natural extends Cliente {
    private String apellidos;
    private String nombres;
    private LocalDate fechaNac;
    private String dni;
    private String sexo;

    public Natural() {
    }

    public Natural(int idCliente, String direccion, String telefono, String email, 
            String apellidos, String nombres, LocalDate fechaNac, String dni, String sexo) {
        super(idCliente, direccion, telefono, email);
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.fechaNac = fechaNac;
        this.dni = dni;
        this.sexo = sexo;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return "Natural{" + "apellidos=" + apellidos + ", nombres=" + nombres + ", fechaNac=" + fechaNac + ", dni=" + dni + ", sexo=" + sexo + ", " + super.toString() + '}';
    }   
}
