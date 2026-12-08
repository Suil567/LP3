package persistencia;

import java.util.ArrayList;
import java.util.List;
import modelo.Componente;
import modelo.Configuracion;
import modelo.Usuario;

// Caja simple con todo lo que se guarda/carga en el archivo.
public class DatosPC {
    public final List<Componente> componentes = new ArrayList<>();
    public final List<Usuario> usuarios = new ArrayList<>();
    public final List<Configuracion> configuraciones = new ArrayList<>();
}
