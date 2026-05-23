
package Ejercicio3;

import java.time.LocalDate;

public class Personal {
    private int idPersonal;
    private String apellido;
    private String nombre;
    private String dni;
    private LocalDate fechaNacimiento;
    private Puesto puesto;
    private Personal jefe;

    public Personal() {
    }

    public Personal(int idPersonal, String apellido, String nombre, String dni, LocalDate fechaNacimiento, Puesto puesto, Personal jefe) {
        this.idPersonal = idPersonal;
        this.apellido = apellido;
        this.nombre = nombre;
        this.dni = dni;
        this.fechaNacimiento = fechaNacimiento;
        this.puesto = puesto;
        this.jefe = jefe;
    }

    public int getIdPersonal() {
        return idPersonal;
    }

    public void setIdPersonal(int idPersonal) {
        this.idPersonal = idPersonal;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Puesto getPuesto() {
        return puesto;
    }

    public void setPuesto(Puesto puesto) {
        this.puesto = puesto;
    }

    public Personal getJefe() {
        return jefe;
    }

    public void setJefe(Personal jefe) {
        this.jefe = jefe;
    }

    @Override
    public String toString() {
        return "Personal{" + "idPersonal=" + idPersonal + ", apellido=" + apellido + ", nombre=" + nombre + ", dni=" + dni + ", fechaNacimiento=" + fechaNacimiento + ", puesto=" + puesto + ", jefe=" + (jefe != null ? jefe.getNombre() : "ninguno") + '}';
    }
    
}
