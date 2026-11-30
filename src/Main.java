

public class Main {

    public static void main(String[] args) {

        Repositorio repo = new Repositorio("tienda-online");

        // Registrar: los commits nacen dentro del repositorio
        repo.registrarCommit("a1b2c3", "Ana", "Estructura inicial del proyecto");
        repo.registrarCommit("d4e5f6", "Luis", "Agrega modelo de usuario");
        repo.registrarCommit("g7h8i9", "Ana", "Pantalla de login");
        repo.registrarCommit("j1k2l3", "María", "Conexión a base de datos");
        repo.registrarCommit("m4n5o6", "Ana", "Corrige validación de correo");
        repo.registrarCommit("p7q8r9", "Luis", "Agrega carrito de compras");

        System.out.println("=== Historial ===");
        System.out.println(repo.mostrarHistorial());

        // Buscar
        System.out.println("=== Buscar ===");
        Commit encontrado = repo.buscarPorCodigo("j1k2l3");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion());
        }
        if (repo.buscarPorCodigo("zzz999") == null) {
            System.out.println("zzz999: no existe (retornó null)");
        }
        System.out.println();

        // Contar por autor
        System.out.println("=== Contar por autor ===");
        System.out.println("Ana: " + repo.contarPorAutor("Ana"));
        System.out.println("Luis: " + repo.contarPorAutor("Luis"));
        System.out.println("María: " + repo.contarPorAutor("María"));
        System.out.println();

        // Eliminar último
        System.out.println("=== Eliminar último ===");
        Commit eliminado = repo.eliminarUltimoCommit();
        if (eliminado != null) {
            System.out.println("Eliminado: " + eliminado.mostrarInformacion());
        }
        System.out.println();

        // Desafío: código duplicado
        System.out.println("=== Desafío ===");
        boolean registrado = repo.registrarCommit("a1b2c3", "Pedro", "Commit repetido");
        System.out.println("Registrar a1b2c3 otra vez: " + (registrado ? "registrado" : "rechazado, código duplicado"));
        System.out.println();

        System.out.println(repo.mostrarHistorial());
    }
}

