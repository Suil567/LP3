package app;

import comando.*;
import estrategia.*;
import excepciones.DatoInvalidoException;
import modelo.*;

// Prueba rápida del modelo por consola. Aquí sí se permite System.out (no es parte del Modelo).
public class Prueba {
    public static void main(String[] args) {
        Componente cpu = new Componente("Ryzen 5", TipoComponente.PROCESADOR, 800, 65, "AM5", 0);
        Componente placa = new Componente("Placa B650", TipoComponente.PLACA_MADRE, 700, 40, "AM5", 0);
        Componente fuente = new Componente("Fuente 500W", TipoComponente.FUENTE, 250, 0, "", 500);

        Configuracion pc = new Configuracion("Mi PC", new Usuario("Ana", true));
        pc.agregarObservador(() -> System.out.println("¡La configuración cambió!"));

        HistorialComandos historial = new HistorialComandos();
        historial.ejecutar(new AgregarComponenteComando(pc, cpu));
        historial.ejecutar(new AgregarComponenteComando(pc, placa));
        historial.ejecutar(new AgregarComponenteComando(pc, fuente));

        Cotizacion cot = new Cotizacion(pc, new SinDescuento());
        System.out.println("Subtotal: " + cot.getSubtotal());
        cot.setEstrategia(new DescuentoEstudiante());
        System.out.println("Total con descuento: " + cot.getTotal());
        cot.setEstrategia(new OtrosDescuentos(true, 5, 2)); // 5 % x 2 personas
        System.out.println("Total con OtrosDescuentos: " + cot.getTotal());
        System.out.println("Consumo: " + pc.calcularConsumo() + " W");
        System.out.println("Problemas: " + pc.verificarCompatibilidad());

        historial.deshacer();
        System.out.println("Componentes tras deshacer: " + pc.getComponentes());

        try {
            new OtrosDescuentos(true, -5, 1); // negativo: debe fallar
        } catch (DatoInvalidoException e) {
            System.out.println("Validación OK: " + e.getMessage());
        }
    }
}
