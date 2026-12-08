package modelo;

import java.util.ArrayList;
import java.util.List;
import excepciones.DatoInvalidoException;
import observer.Sujeto;

// Todos los componentes registrados. Avisa (Observer) cuando cambia.
public class Catalogo extends Sujeto {
    private List<Componente> componentes = new ArrayList<>();

    public void agregar(Componente c) {
        if (existeNombre(c.getNombre(), null)) {
            throw new DatoInvalidoException("Ya existe un componente con ese nombre");
        }
        componentes.add(c);
        avisar();
    }

    public void modificar(Componente c, String nombre, double precio, int consumoW,
                          String socket, int potenciaW) {
        // el nombre nuevo tampoco puede repetirse (ignoramos al propio componente)
        if (nombre != null && existeNombre(nombre.trim(), c)) {
            throw new DatoInvalidoException("Ya existe un componente con ese nombre");
        }
        c.modificar(nombre, precio, consumoW, socket, potenciaW);
        avisar();
    }

    // Devuelve los componentes cuyo nombre contiene el texto (sin importar mayúsculas).
    public List<Componente> buscar(String texto) {
        List<Componente> resultado = new ArrayList<>();
        for (Componente c : componentes) {
            if (c.getNombre().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    // Se usa al cargar un archivo: cambia todo el catálogo de una vez.
    public void reemplazarTodo(List<Componente> nuevos) {
        for (int i = 0; i < nuevos.size(); i++) {
            for (int j = i + 1; j < nuevos.size(); j++) {
                if (nuevos.get(i).getNombre().equalsIgnoreCase(nuevos.get(j).getNombre())) {
                    throw new DatoInvalidoException("Hay componentes repetidos: " + nuevos.get(i).getNombre());
                }
            }
        }
        componentes = new ArrayList<>(nuevos);
        avisar();
    }

    private boolean existeNombre(String nombre, Componente ignorar) {
        for (Componente existente : componentes) {
            if (existente != ignorar && existente.getNombre().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    // Devolvemos una copia para que nadie modifique la lista por fuera.
    public List<Componente> getComponentes() { return new ArrayList<>(componentes); }
}
