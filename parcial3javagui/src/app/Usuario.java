package app;

public class Usuario {
    private String nombre;
    private String apellido;
    private int edad;
    private String telefono;
    private String tipo;

    public Usuario(String nombre, String apellido, int edad, String telefono, String tipo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.telefono = telefono;
        this.tipo = tipo;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public String getTipo() {
        return tipo;
    }

    // NECESARIO PARA MOSTRAR DATOS EN LA VENTANA
    public String getDatos() {
        return "Nombre: " + getNombreCompleto() +
               "\nEdad: " + edad +
               "\nTeléfono: " + telefono +
               "\nTipo: " + tipo;
    }

    @Override
    public String toString() {
        return getDatos();
    }
}