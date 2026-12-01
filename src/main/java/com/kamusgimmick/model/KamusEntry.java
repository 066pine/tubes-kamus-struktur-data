package com.kamusgimmick.model;

/** Satu entri kamus: pasangan kata Indonesia - Inggris beserta informasinya. */
public final class KamusEntry {
    private final String indonesia;
    private final String inggris;
    private final String jenis;
    private final String definisi;
    private final String contoh;
    private final String gimmick;

    public KamusEntry(String indonesia, String inggris, String jenis,
                      String definisi, String contoh, String gimmick) {
        this.indonesia = indonesia;
        this.inggris = inggris;
        this.jenis = jenis;
        this.definisi = definisi;
        this.contoh = contoh;
        this.gimmick = gimmick;
    }

    public String indonesia() { return indonesia; }
    public String inggris() { return inggris; }
    public String jenis() { return jenis; }
    public String definisi() { return definisi; }
    public String contoh() { return contoh; }
    public String gimmick() { return gimmick; }

    public boolean punyaGimmick() {
        return gimmick != null && !gimmick.isBlank();
    }

    @Override
    public String toString() {
        return indonesia + " = " + inggris;
    }
}
