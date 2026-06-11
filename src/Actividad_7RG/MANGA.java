package Actividad_7RG;

// no se puede hacer que una clase herede 2 clases al mismo tiempo
public class MANGA extends LIBRO /*, materialdigital */ {

    private int NUMEROTOMO;
    private String ILUSTRADOR;

    public MANGA() {
        super();
    }

    public MANGA(String TITULO, String AUTOR, int EJEMPLARES, int PRESTADOS,
                 int NUMEROTOMO, String ILUSTRADOR) {

        super(TITULO, AUTOR, EJEMPLARES, PRESTADOS);

        this.NUMEROTOMO = NUMEROTOMO;
        this.ILUSTRADOR = ILUSTRADOR;
    }

    public MANGA(MANGA M) {
        super(M);

        this.NUMEROTOMO = M.NUMEROTOMO;
        this.ILUSTRADOR = M.ILUSTRADOR;
    }

    public int getNumeroTomo() {
        return NUMEROTOMO;
    }

    public void setNumeroTomo(int NUMEROTOMO) {
        this.NUMEROTOMO = NUMEROTOMO;
    }

    public String getIlustrador() {
        return ILUSTRADOR;
    }

    public void setIlustrador(String ILUSTRADOR) {
        this.ILUSTRADOR = ILUSTRADOR;
    }

    @Override
    public String toString() {
        return "\n=== MANGA ===\n" +
               super.toString() +
               "\nNúmero de tomo: " + NUMEROTOMO +
               "\nIlustrador: " + ILUSTRADOR;
    }
}