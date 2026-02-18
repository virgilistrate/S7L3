package virgilistrate.S7L3.entities2;


public interface ElementoLibro {
    int getNumeroPagine();


    default void stampa() {
        stampa("");
    }


    void stampa(String indent);
}
