/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enums;

/**
 *
 * @author HP
 */
public enum statusPeminjaman {
    DIPINJAM("dipinjam"),
    DIKEMBALIKAN("dikembalikan");
    
    private final String value;

    statusPeminjaman(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    // Konversi dari String database ke enum
    public static statusPeminjaman fromString(String value) {
        for (statusPeminjaman status : statusPeminjaman.values()) {
            if (status.value.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Status tidak dikenali: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}
