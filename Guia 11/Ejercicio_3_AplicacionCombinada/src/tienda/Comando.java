package tienda;

// PATRÓN COMMAND: cada acción del usuario es un objeto que se puede ejecutar y deshacer
public interface Comando {

    void ejecutar();

    void deshacer();

    String getDescripcion();
}
