package virgilistrate.S7L3.entities;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;

public class InfoAdapter implements DataSource {
    private final Info info;

    public InfoAdapter(Info info) {
        this.info = info;
    }

    @Override
    public String getNomeCompleto() {
        String nome = info.getNome();
        String cognome = info.getCognome();

        nome = (nome == null) ? "" : nome.trim();
        cognome = (cognome == null) ? "" : cognome.trim();

        String full = (nome + " " + cognome).trim();
        return full.isEmpty() ? null : full;
    }

    @Override
    public int getEta() {
        Date dn = info.getDataDiNascita();
        if (dn == null) return 0;

        LocalDate nascita = dn.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        LocalDate oggi = LocalDate.now();
        if (nascita.isAfter(oggi)) return 0;

        return Period.between(nascita, oggi).getYears();
    }
}

