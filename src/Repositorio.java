

import java.util.ArrayList;

public class Repositorio {

    private String nombre;
    // Composición: el repositorio crea los commits de su historial
    private ArrayList<Commit> commits;

    public Repositorio(String nombre) {
        this.nombre = nombre;
        this.commits = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    // Desafío: no permite códigos duplicados
    public boolean registrarCommit(String codigo, String autor, String descripcion) {
        if (buscarPorCodigo(codigo) != null) {
            return false;
        }
        commits.add(new Commit(codigo, autor, descripcion));
        return true;
    }

    public Commit eliminarUltimoCommit() {
        if (commits.isEmpty()) {
            return null;
        }
        return commits.remove(commits.size() - 1);
    }

    public Commit buscarPorCodigo(String codigo) {
        for (Commit c : commits) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    public int contarPorAutor(String autor) {
        int contador = 0;
        for (Commit c : commits) {
            if (c.getAutor().equals(autor)) {
                contador++;
            }
        }
        return contador;
    }

    public String mostrarHistorial() {
        String resultado = "Repositorio: " + nombre + "\n";
        for (int i = 0; i < commits.size(); i++) {
            resultado += (i + 1) + ". " + commits.get(i).mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
