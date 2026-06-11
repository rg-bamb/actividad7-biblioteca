package Actividad_7RG;

public class LIBRO {

    private String TITULO;
    private String AUTOR;
    private int EJEMPLARES;
    private int PRESTADOS;

    public LIBRO() {
    }

    public LIBRO(String TITULO, String AUTOR, int EJEMPLARES, int PRESTADOS) {
        this.TITULO = TITULO;
        this.AUTOR = AUTOR;
        this.EJEMPLARES = EJEMPLARES;
        this.PRESTADOS = PRESTADOS;
    }

    public LIBRO(LIBRO L) {
        this.TITULO = L.TITULO;
        this.AUTOR = L.AUTOR;
        this.EJEMPLARES = L.EJEMPLARES;
        this.PRESTADOS = L.PRESTADOS;
    }

    public String getTitulo() {
        return TITULO;
    }

    public void setTitulo(String TITULO) {
        this.TITULO = TITULO;
    }

    public String getAutor() {
        return AUTOR;
    }

    public void setAutor(String AUTOR) {
        this.AUTOR = AUTOR;
    }

    public int getEjemplares() {
        return EJEMPLARES;
    }

    public void setEjemplares(int EJEMPLARES) {
        this.EJEMPLARES = EJEMPLARES;
    }

    public int getPrestados() {
        return PRESTADOS;
    }

    public void setPrestados(int PRESTADOS) {
        this.PRESTADOS = PRESTADOS;
    }

    public boolean prestamo() {
        if (PRESTADOS < EJEMPLARES) {
            PRESTADOS++;
            return true;
        }
        return false;
    }

    public boolean devolucion() {
        if (PRESTADOS > 0) {
            PRESTADOS--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Título: " + TITULO +
               "\nAutor: " + AUTOR +
               "\nEjemplares: " + EJEMPLARES +
               "\nPrestados: " + PRESTADOS;
    }
}