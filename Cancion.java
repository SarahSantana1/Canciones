public class Cancion {

    String nombre;
    String artista;
    String album;
    String genero;
    int salida;

    // Constructor
    public Cancion(String nombre, String artista, String album, String genero, int anio) {

        
        this.nombre = nombre;
        this.artista = artista;
        this.album = album;
        this.genero = genero;
        this.salida = salida;
    }

    public void mostrar() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Artista: " + artista);
        System.out.println("Album: " + album);
        System.out.println("Genero: " + genero);
        System.out.println("Año: " + salida);
        System.out.println("--------------------");
    }
}