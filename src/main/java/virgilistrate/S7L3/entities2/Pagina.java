package virgilistrate.S7L3.entities2;


public class Pagina implements ElementoLibro {
    private final int numero;
    private final String contenuto;
    public Pagina(int numero, String contenuto) {
        this.numero = numero;
        this.contenuto = contenuto;
    }

    @Override
    public int getNumeroPagine() {
        return 1;
    }

    @Override
    public void stampa(String indent) {
        System.out.println(indent + "- Pagina " + numero + ": " + contenuto);
    }
}
