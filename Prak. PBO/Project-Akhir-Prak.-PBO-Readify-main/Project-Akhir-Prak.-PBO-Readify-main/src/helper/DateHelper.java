/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helper;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author ASUS
 */

//helper ini berfungsi untuk operasi tanggal pada aplikasi Readify
public class DateHelper {
    private static final DateTimeFormatter FORMATTER = 
            DateTimeFormatter.ofPattern("dd MMMM yyyy", 
                    new java.util.Locale("id", "ID"));
    
    private DateHelper(){}
    
    //format java.sql.date ke string "dd MMMM yyyy" (misal: 24 mei 2020)
    public static String formatTanggal(Date date){
        if(date == null) return "-";
        return date.toLocalDate().format(FORMATTER);
    }
    
    //hitung selisih hari antara tanggal kembali dan tanggal hari ini
    //negatif = sudah terlambat, positif = masih ada sisa hari
    public static long hitungSisaHari(Date tanggalKembali){
        if(tanggalKembali == null) return 0;
        return ChronoUnit.DAYS.between(LocalDate.now(), tanggalKembali.toLocalDate());
    }
    
    //mengecek apakah peminjaman udah terlambat
    public static boolean isTerlambat(Date tanggalKembali){
        return hitungSisaHari(tanggalKembali) < 0;
    }
    
    //ambil tanggal hari ini sebagai java.sql.date
    public static Date hariIni(){
        return Date.valueOf(LocalDate.now());
    }
    
    //ambil tanggal kembali berdasarkan durasi hari dari hari ini
    public static Date tanggalKembali(int durasiHari){
        return Date.valueOf(LocalDate.now().plusDays(durasiHari));
    }
    
    //tampilkan sisa hari sebagai label yang ramah pengguna
    public static String labelSisaHari(Date tanggalKembali){
        long sisa = hitungSisaHari(tanggalKembali);
        if(sisa > 0){
            return "Terlambat " + Math.abs(sisa) + " hari";
        } else if(sisa == 0){
            return "Jatuh tempo hari ini";
        } else {
            return "Sisa " + sisa + " hari";
        }
    }
}
