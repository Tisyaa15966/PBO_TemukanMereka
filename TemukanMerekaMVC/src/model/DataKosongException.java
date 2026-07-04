package model;

// --- 2. CUSTOM EXCEPTION ---
public class DataKosongException extends Exception {
    public DataKosongException(String pesan) {
        super(pesan);
    }
}