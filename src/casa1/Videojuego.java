package casa1;

public class Videojuego {
    public String nombre;
    public String genero;
    String version;
    boolean activo;

    public void mostrarInformacion() {
        String estado = activo ? "Corriendo" : "Cerrado";
        System.out.println(nombre + " [" + genero + "] | v" + version + " -> " + estado);
    }

    public void iniciar() {
        activo = true;
    }

    void cerrar() {
        activo = false;
    }

    void mostrarVersion() {
        System.out.println("Build de " + nombre + ": " + version);
    }
}
