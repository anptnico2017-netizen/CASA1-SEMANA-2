package casa1;

public class Main {
    public static void main(String[] args) {
        Videojuego j1 = new Videojuego();
        j1.nombre = "Hollow Knight";
        j1.genero = "Metroidvania";
        j1.version = "1.5.78";
        j1.activo = false;

        Videojuego j2 = new Videojuego();
        j2.nombre = "Hades";
        j2.genero = "Roguelike";
        j2.version = "1.38";
        j2.activo = false;

        Videojuego j3 = new Videojuego();
        j3.nombre = "Celeste";
        j3.genero = "Plataformas";
        j3.version = "1.4.0";
        j3.activo = false;

        j2.iniciar();
        j1.mostrarInformacion();
        j2.mostrarInformacion();
        j3.mostrarInformacion();
        j2.mostrarVersion();
        j2.cerrar();
    }
}
