package modelo;

// Persona que arma configuraciones y cotizaciones.
public class Usuario {
    private final String nombre;
    private final boolean esEstudiante; // sirve para el descuento de estudiante

    public Usuario(String nombre, boolean esEstudiante) {
        this.nombre = Validacion.textoSeguro("El nombre del usuario", nombre);
        this.esEstudiante = esEstudiante;
    }

    public String getNombre() { return nombre; }
    public boolean esEstudiante() { return esEstudiante; }

    @Override
    public String toString() { return nombre; } // así se ve en los JComboBox
}
