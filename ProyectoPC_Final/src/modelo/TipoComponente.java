package modelo;

// Lista fija de tipos posibles (así nadie escribe "ram" o "RAM " distinto).
public enum TipoComponente {
    PROCESADOR("Procesador"),
    PLACA_MADRE("Placa madre"),
    RAM("RAM"),
    TARJETA_GRAFICA("Tarjeta gráfica"),
    ALMACENAMIENTO("Almacenamiento"),
    FUENTE("Fuente");

    private final String etiqueta; // texto bonito para mostrar en pantalla

    TipoComponente(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() { return etiqueta; }
}
