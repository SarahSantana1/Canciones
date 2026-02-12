public class Main {

    public static void main(String[] args) {

        Cancion c1 = new Cancion("As It Was", "Harry Styles", "Harry's House", "Pop", 2022);
        Cancion c2 = new Cancion("Perfect", "Ed Sheeran", "Divide", "Pop", 2017);
        Cancion c3 = new Cancion("Halo", "Beyonce", "I Am... Sasha Fierce", "Pop", 2008);
        Cancion c4 = new Cancion("Rolling in the Deep", "Adele", "21", "Pop", 2010);
        Cancion c5 = new Cancion("Viva La Vida", "Coldplay", "Viva La Vida or Death and All His Friends", "Rock", 2008);

        c1.mostrar();
        c2.mostrar();
        c3.mostrar();
        c4.mostrar();
        c5.mostrar();
    }
    
}