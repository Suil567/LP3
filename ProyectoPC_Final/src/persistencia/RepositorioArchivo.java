package persistencia;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.function.IntConsumer;
import excepciones.DatoInvalidoException;
import modelo.Componente;
import modelo.Configuracion;
import modelo.TipoComponente;
import modelo.Usuario;

// Guarda y lee los datos en un archivo de texto. Una línea por dato, separado por ";":
//   USUARIO;nombre;esEstudiante
//   COMPONENTE;nombre;TIPO;precio;consumoW;socket;potenciaW
//   CONFIG;nombre;usuario;componente1|componente2|...
// No usa Swing: avisa el avance con un IntConsumer (un porcentaje de 0 a 100).
public class RepositorioArchivo {
    private static final String ENCABEZADO = "PC_DATOS_V1";

    // Convierte los objetos del modelo en líneas de texto.
    public List<String> crearLineas(List<Componente> componentes, List<Usuario> usuarios,
                                    List<Configuracion> configuraciones) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO);
        for (Usuario u : usuarios) {
            lineas.add("USUARIO;" + u.getNombre() + ";" + u.esEstudiante());
        }
        for (Componente c : componentes) {
            lineas.add("COMPONENTE;" + c.getNombre() + ";" + c.getTipo().name() + ";" + c.getPrecio()
                    + ";" + c.getConsumoW() + ";" + c.getSocket() + ";" + c.getPotenciaW());
        }
        for (Configuracion cf : configuraciones) {
            StringBuilder nombres = new StringBuilder();
            for (Componente c : cf.getComponentes()) {
                if (nombres.length() > 0) nombres.append("|");
                nombres.append(c.getNombre());
            }
            lineas.add("CONFIG;" + cf.getNombre() + ";" + cf.getUsuario().getNombre() + ";" + nombres);
        }
        return lineas;
    }

    // Escribe las líneas en el archivo, avisando el avance.
    public void escribir(File archivo, List<String> lineas, IntConsumer progreso) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(archivo.toPath(), StandardCharsets.UTF_8)) {
            for (int i = 0; i < lineas.size(); i++) {
                w.write(lineas.get(i));
                w.newLine();
                progreso.accept((i + 1) * 100 / lineas.size());
            }
        }
    }

    // Lee el archivo y crea objetos NUEVOS (no toca el modelo que está en uso).
    public DatosPC cargar(File archivo, IntConsumer progreso) throws IOException {
        List<String> lineas = Files.readAllLines(archivo.toPath(), StandardCharsets.UTF_8);
        if (lineas.isEmpty() || !lineas.get(0).trim().equals(ENCABEZADO)) {
            throw new DatoInvalidoException("El archivo no es un archivo de datos válido de este programa");
        }
        DatosPC datos = new DatosPC();
        Set<String> nombresUsados = new HashSet<>();

        for (int i = 1; i < lineas.size(); i++) {
            String linea = lineas.get(i);
            if (!linea.trim().isEmpty()) {
                try {
                    leerLinea(linea, datos, nombresUsados);
                } catch (NumberFormatException e) { // un número mal escrito
                    throw new DatoInvalidoException("Línea " + (i + 1) + " inválida: hay un número mal escrito");
                } catch (IllegalArgumentException e) { // el tipo de componente no existe
                    throw new DatoInvalidoException("Línea " + (i + 1) + " inválida: tipo de componente desconocido");
                } catch (DatoInvalidoException e) { // cualquier otra regla que no se cumple
                    throw new DatoInvalidoException("Línea " + (i + 1) + " inválida: " + e.getMessage());
                }
            }
            progreso.accept((i + 1) * 100 / lineas.size());
        }
        return datos;
    }

    private void leerLinea(String linea, DatosPC datos, Set<String> nombresUsados) {
        String[] p = linea.split(";", -1); // -1 para no perder campos vacíos al final
        if (p[0].equals("USUARIO") && p.length == 3) {
            datos.usuarios.add(new Usuario(p[1], Boolean.parseBoolean(p[2])));
        } else if (p[0].equals("COMPONENTE") && p.length == 7) {
            Componente c = new Componente(p[1], TipoComponente.valueOf(p[2]), Double.parseDouble(p[3]),
                    Integer.parseInt(p[4]), p[5], Integer.parseInt(p[6]));
            if (!nombresUsados.add(c.getNombre().toLowerCase())) {
                throw new DatoInvalidoException("componente repetido: " + c.getNombre());
            }
            datos.componentes.add(c);
        } else if (p[0].equals("CONFIG") && p.length == 4) {
            datos.configuraciones.add(crearConfiguracion(p, datos));
        } else {
            throw new DatoInvalidoException("formato desconocido");
        }
    }

    private Configuracion crearConfiguracion(String[] p, DatosPC datos) {
        Usuario dueno = null;
        for (Usuario u : datos.usuarios) {
            if (u.getNombre().equals(p[2])) dueno = u;
        }
        if (dueno == null) {
            throw new DatoInvalidoException("usuario no encontrado: " + p[2]);
        }
        Configuracion cf = new Configuracion(p[1], dueno);
        if (!p[3].isEmpty()) {
            for (String nombre : p[3].split("\\|")) {
                Componente encontrado = null;
                for (Componente c : datos.componentes) {
                    if (c.getNombre().equals(nombre)) encontrado = c;
                }
                if (encontrado == null) {
                    throw new DatoInvalidoException("componente no encontrado: " + nombre);
                }
                cf.agregar(encontrado);
            }
        }
        return cf;
    }
}
