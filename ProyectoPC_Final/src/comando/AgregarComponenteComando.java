package comando;

import modelo.Componente;
import modelo.Configuracion;

public class AgregarComponenteComando implements Comando {
    private Configuracion configuracion;
    private Componente componente; // guardamos lo necesario para poder deshacer

    public AgregarComponenteComando(Configuracion configuracion, Componente componente) {
        this.configuracion = configuracion;
        this.componente = componente;
    }

    public void ejecutar() { configuracion.agregar(componente); }
    public void deshacer() { configuracion.quitar(componente); } // lo contrario de ejecutar
}
