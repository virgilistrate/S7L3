package virgilistrate.S7L3.entities2;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sezione implements ElementoLibro {
    private final String titolo;
    private final List<ElementoLibro> elementi = new ArrayList<>();

    public Sezione(String titolo) {
        this.titolo = titolo;
    }

    public void add(ElementoLibro e) {
        if (e == null) throw new IllegalArgumentException("Elemento null");
        elementi.add(e);
    }

    public void remove(ElementoLibro e) {
        elementi.remove(e);
    }

    public List<ElementoLibro> getElementi() {
        return Collections.unmodifiableList(elementi);
    }

    @Override
    public int getNumeroPagine() {
        int somma = 0;
        for (ElementoLibro e : elementi) {
            somma += e.getNumeroPagine();
        }
        return somma;
    }

    @Override
    public void stampa(String indent) {
        System.out.println(indent + "* Sezione: " + titolo + " (pagine: " + getNumeroPagine() + ")");
        String next = indent + "  ";
        for (ElementoLibro e : elementi) {
            e.stampa(next);
        }
    }
}
