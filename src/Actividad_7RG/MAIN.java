package Actividad_7RG;

public class MAIN {

    public static void main(String[] args) {

        MANGA MANGA1 = new MANGA("Blue Lock", "Muneyuki Kaneshiro", 12, 0, 18, "Yusuke Nomura");

        MANGA MANGA2 = new MANGA("Jujutsu Kaisen", "Gege Akutami", 7, 0, 25, "Gege Akutami");

        AUDIOLIBRO AUDIO1 = new AUDIOLIBRO("El Principito", "Antoine de Saint-Exupéry", 6, 0, 115, "Diego Ramos");

        AUDIOLIBRO AUDIO2 = new AUDIOLIBRO("Don Quijote de la Mancha", "Miguel de Cervantes", 4, 0, 920, "Laura Martinez");

        MANGA1.prestamo();
        MANGA1.prestamo();

        MANGA2.prestamo();

        AUDIO1.prestamo();

        AUDIO2.prestamo();
        AUDIO2.prestamo();

        AUDIO2.devolucion();

        AUDIO1.SETNARRADOR("Sofia Lopez");

        System.out.println(MANGA1);
        System.out.println();

        System.out.println(MANGA2);
        System.out.println();

        System.out.println(AUDIO1);
        System.out.println();

        System.out.println(AUDIO2);
    }
}