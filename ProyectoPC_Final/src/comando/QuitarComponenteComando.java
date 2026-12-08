package comando;

import modelo.Componente;
import modelo.Configuracion;

public class QuitarComponenteComando implements Comando {
    private Configuracion configuracion;
    private Componente componente;

    public QuitarComponenteComando(Configuracion configuracion, Componente componente) {
        this.configuracion = configuracion;
        this.componente = componente;
    }

    public void ejecutar() { configuracion.quitar(componente); }
    public void deshacer() { configuracion.agregar(componente); }
}
