package virgilistrate.S7L3.entities2;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Libro implements ElementoLibro {
    private final String titolo;
    private final List<String> autori = new ArrayList<>();
    private double prezzo;

    private final List<ElementoLibro> contenuti = new ArrayList<>();

    public Libro(String titolo, double prezzo) {
        this.titolo = titolo;
        this.prezzo = prezzo;
    }

    public void addAutore(String autore) {
        if (autore == null || autore.trim().isEmpty())
            throw new IllegalArgumentException("Autore non valido");
        autori.add(autore.trim());
    }

    public List<String> getAutori() {
        return Collections.unmodifiableList(autori);
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        if (prezzo < 0) throw new IllegalArgumentException("Prezzo negativo");
        this.prezzo = prezzo;
    }

    public void addContenuto(ElementoLibro e) {
        if (e == null) throw new IllegalArgumentException("Elemento null");
        contenuti.add(e);
    }

    public void removeContenuto(ElementoLibro e) {
        contenuti.remove(e);
    }

    public List<ElementoLibro> getContenuti() {
        return Collections.unmodifiableList(contenuti);
    }

    @Override
    public int getNumeroPagine() {
        int somma = 0;
        for (ElementoLibro e : contenuti) {
            somma += e.getNumeroPagine();
        }
        return somma;
    }

    @Override
    public void stampa(String indent) {
        System.out.println(indent + "LIBRO: " + titolo);
        System.out.println(indent + "Autori: " + autori);
        System.out.println(indent + "Prezzo: " + prezzo);
        System.out.println(indent + "Pagine totali: " + getNumeroPagine());
        System.out.println(indent + "Contenuti:");
        String next = indent + "  ";
        for (ElementoLibro e : contenuti) {
            e.stampa(next);
        }
    }
}
