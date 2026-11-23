package strategy;

// Estrategia: cada promoción calcula el precio final según el precio unitario y la cantidad
public interface Promocion {

    double calcularPrecioFinal(double precioUnitario, int cantidad);

    String getNombre();
}
