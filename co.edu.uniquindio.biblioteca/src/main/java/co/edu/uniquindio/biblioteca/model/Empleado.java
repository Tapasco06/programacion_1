package co.edu.uniquindio.biblioteca.model;

public class Empleado {

    private String nombre;
    private String id;
    private String telefono;

    public Empleado() {

    }
    public Empleado(String nombre, String id, String telefono ) {
        this.nombre = nombre;
        this.id = id;
        this.telefono = telefono;
    }

    public String getNombre() {

        return nombre;
    }

    public String getId() {

        return id;
    }

    public String getTelefono() {

        return telefono;
    }

    public void setNombre(String nombre) {

        this.nombre = nombre;
    }

    public void setId(String id) {

        this.id = id;
    }

    public void setTelefono(String telefono) {

        this.telefono = telefono;
    }
    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", id='" + id + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
