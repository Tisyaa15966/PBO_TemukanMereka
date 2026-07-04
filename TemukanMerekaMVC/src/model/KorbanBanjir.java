package model;

// --- 3. ENCAPSULATION & CLASS OBJECT ---
public class KorbanBanjir {
    private String nama;
    private String urlFoto;

    public KorbanBanjir(String nama, String urlFoto) {
        this.nama = nama;
        this.urlFoto = urlFoto;
    }
    public String getNama() { return nama; }
    public String getUrlFoto() { return urlFoto; }
}