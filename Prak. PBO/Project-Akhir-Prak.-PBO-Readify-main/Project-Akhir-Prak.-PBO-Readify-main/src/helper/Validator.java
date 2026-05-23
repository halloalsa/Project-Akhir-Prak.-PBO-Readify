/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helper;
import java.awt.Component;

/**
 *
 * @author ASUS
 */
public class Validator {
    private Validator() {
        // Prevent instantiation
    }

    // Cek apakah field kosong atau hanya spasi
    public static boolean isEmpty(String value) {
        return value == null || value.isBlank();
    }

    // Validasi field wajib diisi — tampilkan pesan error jika kosong
    public static boolean isRequired(Component parent, String value, String namaField) {
        if (isEmpty(value)) {
            UiUtil.showError(parent, namaField + " tidak boleh kosong.");
            return false;
        }
        return true;
    }

    // Validasi panjang minimum karakter
    public static boolean isMinLength(Component parent, String value, int min, String namaField) {
        if (value != null && value.length() < min) {
            UiUtil.showError(parent, namaField + " minimal " + min + " karakter.");
            return false;
        }
        return true;
    }

    // Validasi panjang maksimum karakter
    public static boolean isMaxLength(Component parent, String value, int max, String namaField) {
        if (value != null && value.length() > max) {
            UiUtil.showError(parent, namaField + " maksimal " + max + " karakter.");
            return false;
        }
        return true;
    }

    // Validasi apakah input adalah angka bulat positif
    public static boolean isPositiveInt(Component parent, String value, String namaField) {
        try {
            int angka = Integer.parseInt(value);
            if (angka <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            UiUtil.showError(parent, namaField + " harus berupa angka positif.");
            return false;
        }
        return true;
    }

    // Validasi tahun terbit buku (antara 1000 sampai tahun sekarang)
    public static boolean isTahunValid(Component parent, String value) {
        try {
            int tahun = Integer.parseInt(value);
            int tahunSekarang = java.time.Year.now().getValue();
            if (tahun < 1000 || tahun > tahunSekarang) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            UiUtil.showError(parent, "Tahun terbit tidak valid.");
            return false;
        }
        return true;
    }

    // Validasi konfirmasi password
    public static boolean isPasswordMatch(Component parent, String password, String konfirmasi) {
        if (!password.equals(konfirmasi)) {
            UiUtil.showError(parent, "Password dan konfirmasi password tidak cocok.");
            return false;
        }
        return true;
    }

    // Validasi username: hanya huruf, angka, dan underscore
    public static boolean isUsernameValid(Component parent, String username) {
        if (!username.matches("^[a-zA-Z0-9_]+$")) {
            UiUtil.showError(parent, "Username hanya boleh mengandung huruf, angka, dan underscore (_).");
            return false;
        }
        return true;
    }
}
