package Actividad_7RG;

public final class AUDIOLIBRO extends LIBRO {

    private int DURACION;
    private String NARRADOR;

    public AUDIOLIBRO() {
        super();
    }

    public AUDIOLIBRO(String TITULO, String AUTOR, int EJEMPLARES, int PRESTADOS,
                      int DURACION, String NARRADOR) {

        super(TITULO, AUTOR, EJEMPLARES, PRESTADOS);

        this.DURACION = DURACION;
        this.NARRADOR = NARRADOR;
    }

    public AUDIOLIBRO(AUDIOLIBRO A) {
        super(A);

        this.DURACION = A.DURACION;
        this.NARRADOR = A.NARRADOR;
    }

    public int GETDURACION() {
        return DURACION;
    }

    public void SETDURACION(int DURACION) {
        this.DURACION = DURACION;
    }

    public String GETNARRADOR() {
        return NARRADOR;
    }

    public void SETNARRADOR(String NARRADOR) {
        this.NARRADOR = NARRADOR;
    }

    
    public String toString() {
        return "AUDIOLIBRO" +
               super.toString() +
               "\nduracion: " + DURACION + " min" +
               "\nnarrador: " + NARRADOR;
    }
}