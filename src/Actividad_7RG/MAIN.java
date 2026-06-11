package Actividad_7RG;

public class MAIN {

    public static void MAIN(String[] args) {

        MANGA MANGA1 = new MANGA("Naruto", "Kishimoto", 10, 0, 1, "Kishimoto");

        MANGA MANGA2 = new MANGA("One Piece", "Oda", 8, 0, 105, "Oda");

        AUDIOLIBRO AUDIO1 = new AUDIOLIBRO("El Hobbit", "Tolkien", 5, 0, 680, "Carlos Perez");

        AUDIOLIBRO AUDIO2 = new AUDIOLIBRO("1984", "George Orwell", 3, 0, 520, "Juan Gomez");

        MANGA1.prestamo();
        MANGA1.prestamo();

        MANGA2.prestamo();

        AUDIO1.prestamo();

        AUDIO2.prestamo();
        AUDIO2.prestamo();

        AUDIO2.devolucion();

        AUDIO1.SETNARRADOR("Maria Fernandez");

        System.out.println(MANGA1);
        System.out.println();

        System.out.println(MANGA2);
        System.out.println();

        System.out.println(AUDIO1);
        System.out.println();

        System.out.println(AUDIO2);
    }
}