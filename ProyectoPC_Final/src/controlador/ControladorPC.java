package controlador;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntConsumer;
import javax.swing.SwingWorker;

import comando.AgregarComponenteComando;
import comando.HistorialComandos;
import comando.QuitarComponenteComando;
import estrategia.DescuentoEstudiante;
import estrategia.DescuentoPorVolumen;
import estrategia.EstrategiaDescuento;
import estrategia.OtrosDescuentos;
import estrategia.SinDescuento;
import excepciones.DatoInvalidoException;
import modelo.Catalogo;
import modelo.Componente;
import modelo.Configuracion;
import modelo.Cotizacion;
import modelo.TipoComponente;
import modelo.Usuario;
import observer.Observador;
import persistencia.DatosPC;
import persistencia.RepositorioArchivo;

// CONTROLADOR (la "C" de MVC): es el único que habla con el modelo.
// La vista le pasa lo que el usuario escribió (como texto) y el controlador:
//   1) convierte el texto a números,  2) llama al modelo,  3) deja que los errores
//   (DatoInvalidoException) lleguen a la vista para mostrarlos.
public class ControladorPC {
    private final Catalogo catalogo = new Catalogo();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Configuracion> configuraciones = new ArrayList<>();
    private Configuracion configuracionActual;            // null si todavía no hay ninguna
    private HistorialComandos historial = new HistorialComandos();

    private final List<EstrategiaDescuento> estrategias = new ArrayList<>();
    private EstrategiaDescuento estrategiaActual;

    // Vistas que quieren enterarse de cambios en la configuración actual (alta/baja de Observer)
    private final List<Observador> observadoresConfig = new ArrayList<>();
    private final RepositorioArchivo repositorio = new RepositorioArchivo();

    public ControladorPC() {
        estrategias.add(new SinDescuento());
        estrategias.add(new DescuentoEstudiante());
        estrategias.add(new DescuentoPorVolumen());
        estrategiaActual = estrategias.get(0);
        cargarDatosDeEjemplo();
    }

    // ===================== CATÁLOGO =====================
    public void observarCatalogo(Observador o) { catalogo.agregarObservador(o); }
    public void dejarDeObservarCatalogo(Observador o) { catalogo.quitarObservador(o); }

    public List<Componente> getComponentes() { return catalogo.getComponentes(); }

    public List<Componente> buscarComponentes(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return catalogo.getComponentes();
        }
        return catalogo.buscar(texto.trim());
    }

    public void registrarComponente(String nombre, TipoComponente tipo, String precioTxt,
                                    String consumoTxt, String socket, String potenciaTxt) {
        Componente c = new Componente(nombre, tipo, leerDecimal("El precio", precioTxt),
                leerEntero("El consumo", consumoTxt), socket, leerEntero("La potencia", potenciaTxt));
        catalogo.agregar(c);
    }

    public void modificarComponente(Componente c, String nombre, String precioTxt,
                                    String consumoTxt, String socket, String potenciaTxt) {
        catalogo.modificar(c, nombre, leerDecimal("El precio", precioTxt),
                leerEntero("El consumo", consumoTxt), socket, leerEntero("La potencia", potenciaTxt));
    }

    // ===================== USUARIOS =====================
    public void registrarUsuario(String nombre, boolean esEstudiante) {
        Usuario nuevo = new Usuario(nombre, esEstudiante); // valida el nombre
        for (Usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nuevo.getNombre())) {
                throw new DatoInvalidoException("Ya existe un usuario con ese nombre");
            }
        }
        usuarios.add(nuevo);
    }

    public List<Usuario> getUsuarios() { return new ArrayList<>(usuarios); }

    // ===================== CONFIGURACIONES =====================
    public void crearConfiguracion(String nombre, Usuario usuario) {
        if (usuario == null) {
            throw new DatoInvalidoException("Primero registra y elige un usuario");
        }
        Configuracion nueva = new Configuracion(nombre, usuario); // valida el nombre
        configuraciones.add(nueva);
        cambiarConfiguracion(nueva);
    }

    public List<Configuracion> getConfiguraciones() { return new ArrayList<>(configuraciones); }

    public Configuracion getConfiguracionActual() { return configuracionActual; }

    // Cambia la configuración que se está viendo. Las vistas se dan de baja de la anterior
    // y de alta en la nueva (así nunca reciben avisos de una configuración que ya no usan).
    public void cambiarConfiguracion(Configuracion nueva) {
        if (configuracionActual != null) {
            for (Observador o : observadoresConfig) {
                configuracionActual.quitarObservador(o);
            }
        }
        configuracionActual = nueva;
        historial = new HistorialComandos(); // el historial es de UNA configuración
        if (nueva != null) {
            for (Observador o : observadoresConfig) {
                nueva.agregarObservador(o);
            }
        }
        notificarVistas();
    }

    // Una vista que quiere enterarse de todo lo que afecta a la configuración actual:
    // cambios en ella y cambios en el catálogo (por ejemplo, si cambia un precio).
    public void observarConfiguracion(Observador o) {
        if (!observadoresConfig.contains(o)) {
            observadoresConfig.add(o);
        }
        catalogo.agregarObservador(o);
        if (configuracionActual != null) {
            configuracionActual.agregarObservador(o);
        }
    }

    public void dejarDeObservarConfiguracion(Observador o) {
        observadoresConfig.remove(o);
        catalogo.quitarObservador(o);
        if (configuracionActual != null) {
            configuracionActual.quitarObservador(o);
        }
    }

    public List<Componente> getComponentesConfiguracion() {
        if (configuracionActual == null) {
            return new ArrayList<>();
        }
        return configuracionActual.getComponentes();
    }

    // ===================== COMMAND (agregar / quitar con deshacer y rehacer) =====================
    public void agregarAConfiguracion(Componente c) {
        exigirConfiguracion();
        if (c == null) {
            throw new DatoInvalidoException("Selecciona un componente de la lista de disponibles");
        }
        historial.ejecutar(new AgregarComponenteComando(configuracionActual, c));
    }

    public void quitarDeConfiguracion(Componente c) {
        exigirConfiguracion();
        if (c == null) {
            throw new DatoInvalidoException("Selecciona un componente de la tabla de la configuración");
        }
        historial.ejecutar(new QuitarComponenteComando(configuracionActual, c));
    }

    public void deshacer() { historial.deshacer(); }
    public void rehacer() { historial.rehacer(); }
    public boolean puedeDeshacer() { return historial.puedeDeshacer(); }
    public boolean puedeRehacer() { return historial.puedeRehacer(); }

    // ===================== COTIZACIÓN Y STRATEGY =====================
    public List<String> getNombresEstrategias() {
        List<String> nombres = new ArrayList<>();
        for (EstrategiaDescuento e : estrategias) {
            nombres.add(e.getNombre());
        }
        return nombres;
    }

    public void elegirEstrategia(int indice) {
        estrategiaActual = estrategias.get(indice);
        notificarVistas();
    }

    // Crea el descuento personalizado con lo que el usuario escribió y lo deja activo.
    public void crearDescuentoPersonalizado(boolean esPorcentaje, String valorTxt, String personasTxt) {
        double valor = leerDecimal("El descuento", valorTxt);
        int personas = leerEntero("La cantidad de personas", personasTxt, false);
        estrategiaActual = new OtrosDescuentos(esPorcentaje, valor, personas); // valida los datos
        notificarVistas();
    }

    public String getNombreEstrategia() { return estrategiaActual.getNombre(); }

    public double getSubtotal() {
        Cotizacion c = cotizacionActual();
        return (c == null) ? 0 : c.getSubtotal();
    }

    public double getDescuento() {
        Cotizacion c = cotizacionActual();
        return (c == null) ? 0 : c.getDescuento();
    }

    public double getTotal() {
        Cotizacion c = cotizacionActual();
        return (c == null) ? 0 : c.getTotal();
    }

    public int getConsumo() {
        return (configuracionActual == null) ? 0 : configuracionActual.calcularConsumo();
    }

    public List<String> getProblemas() {
        if (configuracionActual == null) {
            return new ArrayList<>();
        }
        return configuracionActual.verificarCompatibilidad();
    }

    public String generarTextoCotizacion() {
        Cotizacion c = cotizacionActual();
        if (c == null) {
            return "No hay ninguna configuración seleccionada.\nCrea una en la pestaña \"Configuración\".";
        }
        return c.generarResumen();
    }

    // ===================== ARCHIVOS (tareas lentas con SwingWorker) =====================
    public void guardarDatos(File archivo, EscuchaTarea escucha) {
        // Armamos las líneas AHORA (en el hilo de la interfaz) y en segundo plano solo escribimos.
        List<String> lineas = repositorio.crearLineas(catalogo.getComponentes(), usuarios, configuraciones);
        ejecutarEnSegundoPlano("Guardando datos...", progreso -> {
            repositorio.escribir(archivo, lineas, progreso);
            return null;
        }, escucha);
    }

    public void cargarDatos(File archivo, EscuchaTarea escucha) {
        ejecutarEnSegundoPlano("Cargando datos...", progreso -> {
            DatosPC datos = repositorio.cargar(archivo, progreso);
            // Esto se ejecuta después, en el hilo de la interfaz (no en el de fondo)
            return () -> aplicarDatos(datos);
        }, escucha);
    }

    public void exportarCotizacion(File archivo, EscuchaTarea escucha) {
        Cotizacion c = cotizacionActual();
        if (c == null) {
            throw new DatoInvalidoException("No hay ninguna configuración para cotizar");
        }
        List<String> lineas = Arrays.asList(c.generarResumen().split("\n"));
        ejecutarEnSegundoPlano("Exportando cotización...", progreso -> {
            repositorio.escribir(archivo, lineas, progreso);
            return null;
        }, escucha);
    }

    private void aplicarDatos(DatosPC datos) {
        cambiarConfiguracion(null); // soltamos la configuración vieja
        catalogo.reemplazarTodo(datos.componentes);
        usuarios.clear();
        usuarios.addAll(datos.usuarios);
        configuraciones.clear();
        configuraciones.addAll(datos.configuraciones);
        cambiarConfiguracion(configuraciones.isEmpty() ? null : configuraciones.get(0));
    }

    // Una tarea lenta: hace su trabajo y devuelve (si quiere) algo que debe ejecutarse al final.
    private interface Tarea {
        Runnable ejecutar(IntConsumer progreso) throws Exception;
    }

    // SwingWorker:
    //  - doInBackground: corre en un hilo aparte (no congela la ventana).
    //  - process:        recibe los mensajes publicados; corre en el hilo de la interfaz.
    //  - done:           termina la tarea; corre en el hilo de la interfaz.
    private void ejecutarEnSegundoPlano(String mensajeInicial, Tarea tarea, EscuchaTarea escucha) {
        SwingWorker<Runnable, String> worker = new SwingWorker<Runnable, String>() {
            @Override
            protected Runnable doInBackground() throws Exception {
                publish(mensajeInicial);
                return tarea.ejecutar(porcentaje -> {
                    setProgress(Math.max(0, Math.min(100, porcentaje)));
                    // Pausa muy corta SOLO para que la barra de progreso se alcance a ver
                    // (con pocos datos el archivo se guardaría en un instante).
                    try {
                        Thread.sleep(25);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }

            @Override
            protected void process(List<String> mensajes) {
                escucha.alMensaje(mensajes.get(mensajes.size() - 1));
            }

            @Override
            protected void done() {
                try {
                    Runnable alFinal = get();
                    if (alFinal != null) {
                        alFinal.run();
                    }
                    escucha.alTerminar(null);
                } catch (Exception e) {
                    Throwable causa = (e.getCause() != null) ? e.getCause() : e;
                    String texto = (causa.getMessage() != null) ? causa.getMessage() : causa.toString();
                    if (!(causa instanceof DatoInvalidoException)) {
                        texto = "No se pudo completar la operación con el archivo: " + texto;
                    }
                    escucha.alTerminar(texto);
                }
            }
        };
        // El avance (setProgress) llega aquí, en el hilo de la interfaz
        worker.addPropertyChangeListener(evento -> {
            if ("progress".equals(evento.getPropertyName())) {
                escucha.alAvanzar((Integer) evento.getNewValue());
            }
        });
        worker.execute();
    }

    // ===================== AUXILIARES =====================
    private Cotizacion cotizacionActual() {
        if (configuracionActual == null) {
            return null;
        }
        return new Cotizacion(configuracionActual, estrategiaActual);
    }

    private void exigirConfiguracion() {
        if (configuracionActual == null) {
            throw new DatoInvalidoException("Primero crea o elige una configuración");
        }
    }

    // Les avisa a las vistas aunque el cambio no venga del modelo (ej. cambió la estrategia)
    private void notificarVistas() {
        for (Observador o : new ArrayList<>(observadoresConfig)) {
            o.actualizar();
        }
    }

    private double leerDecimal(String campo, String texto) {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException(campo + " debe ser un número (ejemplo: 250.50)");
        }
    }

    private int leerEntero(String campo, String texto) {
        return leerEntero(campo, texto, true);
    }

    // Si el campo está vacío y vacioEsCero es true, se toma como 0.
    private int leerEntero(String campo, String texto, boolean vacioEsCero) {
        String limpio = (texto == null) ? "" : texto.trim();
        if (limpio.isEmpty() && vacioEsCero) {
            return 0;
        }
        try {
            return Integer.parseInt(limpio);
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException(campo + " debe ser un número entero");
        }
    }

    // Datos de ejemplo para que el programa se pueda probar apenas se abre
    // (los precios son inventados; cámbienlos o cárguen su propio archivo).
    private void cargarDatosDeEjemplo() {
        usuarios.add(new Usuario("Ana", true));
        usuarios.add(new Usuario("Luis", false));

        catalogo.agregar(new Componente("Ryzen 5 7600", TipoComponente.PROCESADOR, 800, 65, "AM5", 0));
        catalogo.agregar(new Componente("Ryzen 7 7700", TipoComponente.PROCESADOR, 1100, 65, "AM5", 0));
        catalogo.agregar(new Componente("Core i5-13400", TipoComponente.PROCESADOR, 750, 65, "LGA1700", 0));
        catalogo.agregar(new Componente("Placa B650", TipoComponente.PLACA_MADRE, 700, 40, "AM5", 0));
        catalogo.agregar(new Componente("Placa B760", TipoComponente.PLACA_MADRE, 650, 40, "LGA1700", 0));
        catalogo.agregar(new Componente("RAM DDR5 16GB", TipoComponente.RAM, 300, 10, "", 0));
        catalogo.agregar(new Componente("RAM DDR5 32GB", TipoComponente.RAM, 550, 15, "", 0));
        catalogo.agregar(new Componente("RTX 4060", TipoComponente.TARJETA_GRAFICA, 1400, 115, "", 0));
        catalogo.agregar(new Componente("SSD NVMe 1TB", TipoComponente.ALMACENAMIENTO, 350, 5, "", 0));
        catalogo.agregar(new Componente("Fuente 500W", TipoComponente.FUENTE, 250, 0, "", 500));
        catalogo.agregar(new Componente("Fuente 750W", TipoComponente.FUENTE, 400, 0, "", 750));

        Configuracion ejemplo = new Configuracion("PC de ejemplo", usuarios.get(0));
        configuraciones.add(ejemplo);
        configuracionActual = ejemplo;
    }
}
