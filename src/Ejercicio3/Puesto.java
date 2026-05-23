
package Ejercicio3;

public class Puesto {
    private int idPuesto;
    private String descripcion;
    private Double sueldo;

    public Puesto() {
    }

    public Puesto(int idPuesto, String descripcion, Double sueldo) {
        this.idPuesto = idPuesto;
        this.descripcion = descripcion;
        this.sueldo = sueldo;
    }

    public int getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(int idPuesto) {
        this.idPuesto = idPuesto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getSueldo() {
        return sueldo;
    }

    public void setSueldo(Double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return "Puesto{" + "idPuesto=" + idPuesto + ", descripcion=" + descripcion + ", sueldo=" + sueldo + '}';
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
