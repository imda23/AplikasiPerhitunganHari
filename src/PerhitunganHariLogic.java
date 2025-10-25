
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Dimas
 */
public class PerhitunganHariLogic {
    /**
     * Menghitung jumlah hari dalam bulan tertentu
     * @param bulan bulan (1-12)
     * @param tahun tahun
     * @return jumlah hari dalam bulan tersebut
     */
    public int hitungJumlahHari(int bulan, int tahun) {
        YearMonth yearMonth = YearMonth.of(tahun, bulan);
        return yearMonth.lengthOfMonth();
    }
    
    /**
     * Mendapatkan hari pertama dalam bulan
     * @param bulan bulan (1-12)
     * @param tahun tahun
     * @return LocalDate hari pertama
     */
    public LocalDate getHariPertama(int bulan, int tahun) {
        YearMonth yearMonth = YearMonth.of(tahun, bulan);
        return yearMonth.atDay(1);
    }
    
    /**
     * Mendapatkan hari terakhir dalam bulan
     * @param bulan bulan (1-12)
     * @param tahun tahun
     * @return LocalDate hari terakhir
     */
    public LocalDate getHariTerakhir(int bulan, int tahun) {
        YearMonth yearMonth = YearMonth.of(tahun, bulan);
        return yearMonth.atEndOfMonth();
    }
    
    /**
     * Mengecek apakah tahun kabisat
     * @param tahun tahun yang akan dicek
     * @return true jika kabisat, false jika tidak
     */
    public boolean isTahunKabisat(int tahun) {
        return YearMonth.of(tahun, 1).isLeapYear();
    }
    
    /**
     * Mendapatkan nama hari dalam bahasa Indonesia
     * @param tanggal tanggal yang akan dicek
     * @return nama hari (Senin, Selasa, dst)
     */
    public String getNamaHari(LocalDate tanggal) {
        String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", 
                             "Jumat", "Sabtu", "Minggu"};
        return namaHari[tanggal.getDayOfWeek().getValue() - 1];
    }
    
    /**
     * Mendapatkan nama bulan dalam bahasa Indonesia
     * @param bulan bulan (1-12)
     * @return nama bulan
     */
    public String getNamaBulan(int bulan) {
        String[] namaBulan = {"Januari", "Februari", "Maret", "April", 
                              "Mei", "Juni", "Juli", "Agustus", 
                              "September", "Oktober", "November", "Desember"};
        return namaBulan[bulan - 1];
    }
    
    /**
     * Array nama bulan untuk ComboBox
     * @return array nama bulan
     */
    public String[] getDaftarNamaBulan() {
        return new String[]{"Januari", "Februari", "Maret", "April", 
                            "Mei", "Juni", "Juli", "Agustus", 
                            "September", "Oktober", "November", "Desember"};
    }
    
    /**
     * Menghitung selisih hari antara dua tanggal
     * @param tanggalAwal tanggal awal
     * @param tanggalAkhir tanggal akhir
     * @return selisih hari (absolut)
     */
    public long hitungSelisihHari(LocalDate tanggalAwal, LocalDate tanggalAkhir) {
        return Math.abs(ChronoUnit.DAYS.between(tanggalAwal, tanggalAkhir));
    }
    
    /**
     * Menghitung selisih minggu antara dua tanggal
     * @param tanggalAwal tanggal awal
     * @param tanggalAkhir tanggal akhir
     * @return selisih minggu (absolut)
     */
    public long hitungSelisihMinggu(LocalDate tanggalAwal, LocalDate tanggalAkhir) {
        return Math.abs(ChronoUnit.WEEKS.between(tanggalAwal, tanggalAkhir));
    }
    
    /**
     * Menghitung selisih bulan antara dua tanggal
     * @param tanggalAwal tanggal awal
     * @param tanggalAkhir tanggal akhir
     * @return selisih bulan (absolut)
     */
    public long hitungSelisihBulan(LocalDate tanggalAwal, LocalDate tanggalAkhir) {
        return Math.abs(ChronoUnit.MONTHS.between(tanggalAwal, tanggalAkhir));
    }
    
    /**
     * Menghitung selisih tahun antara dua tanggal
     * @param tanggalAwal tanggal awal
     * @param tanggalAkhir tanggal akhir
     * @return selisih tahun (absolut)
     */
    public long hitungSelisihTahun(LocalDate tanggalAwal, LocalDate tanggalAkhir) {
        return Math.abs(ChronoUnit.YEARS.between(tanggalAwal, tanggalAkhir));
    }
    
    /**
     * Membuat string hasil perhitungan lengkap
     * @param bulan bulan (1-12)
     * @param tahun tahun
     * @return string hasil formatted
     */
    public String getHasilLengkap(int bulan, int tahun) {
        StringBuilder hasil = new StringBuilder();
        
        int jumlahHari = hitungJumlahHari(bulan, tahun);
        LocalDate hariPertama = getHariPertama(bulan, tahun);
        LocalDate hariTerakhir = getHariTerakhir(bulan, tahun);
        boolean kabisat = isTahunKabisat(tahun);
        
        hasil.append("╔══════════════════════════════════════╗\n");
        hasil.append("║      HASIL PERHITUNGAN HARI         ║\n");
        hasil.append("╚══════════════════════════════════════╝\n\n");
        
        hasil.append("Bulan      : ").append(getNamaBulan(bulan)).append("\n");
        hasil.append("Tahun      : ").append(tahun).append("\n");
        hasil.append("Jumlah Hari: ").append(jumlahHari).append(" hari\n\n");
        
        hasil.append("─────────────────────────────────────────\n");
        hasil.append("INFORMASI TAMBAHAN\n");
        hasil.append("─────────────────────────────────────────\n\n");
        
        hasil.append("Hari Pertama:\n");
        hasil.append("  • Tanggal: ").append(hariPertama).append("\n");
        hasil.append("  • Hari   : ").append(getNamaHari(hariPertama)).append("\n\n");
        
        hasil.append("Hari Terakhir:\n");
        hasil.append("  • Tanggal: ").append(hariTerakhir).append("\n");
        hasil.append("  • Hari   : ").append(getNamaHari(hariTerakhir)).append("\n\n");
        
        hasil.append("Tahun Kabisat: ").append(kabisat ? "Ya ✓" : "Tidak ✗").append("\n");
        
        if (kabisat && bulan == 2) {
            hasil.append("\n💡 Info: Februari memiliki 29 hari karena tahun kabisat\n");
        }
        
        return hasil.toString();
    }
    
    /**
     * Membuat string hasil selisih hari lengkap
     * @param tanggalAwal tanggal awal
     * @param tanggalAkhir tanggal akhir
     * @return string hasil formatted
     */
    public String getHasilSelisih(LocalDate tanggalAwal, LocalDate tanggalAkhir) {
        StringBuilder hasil = new StringBuilder();
        
        long selisihHari = hitungSelisihHari(tanggalAwal, tanggalAkhir);
        long selisihMinggu = hitungSelisihMinggu(tanggalAwal, tanggalAkhir);
        long selisihBulan = hitungSelisihBulan(tanggalAwal, tanggalAkhir);
        long selisihTahun = hitungSelisihTahun(tanggalAwal, tanggalAkhir);
        
        hasil.append("╔═══════════════════════════════════════╗\n");
        hasil.append("║    SELISIH ANTARA DUA TANGGAL    ║\n");
        hasil.append("╚═══════════════════════════════════════╝\n\n");
        
        hasil.append("Tanggal Awal :\n");
        hasil.append("  • ").append(tanggalAwal).append(" (").append(getNamaHari(tanggalAwal)).append(")\n\n");
        
        hasil.append("Tanggal Akhir:\n");
        hasil.append("  • ").append(tanggalAkhir).append(" (").append(getNamaHari(tanggalAkhir)).append(")\n\n");
        
        hasil.append("─────────────────────────────────────────\n");
        hasil.append("SELISIH WAKTU\n");
        hasil.append("─────────────────────────────────────────\n\n");
        
        hasil.append("  📅 ").append(selisihHari).append(" hari\n");
        hasil.append("  📆 ").append(selisihMinggu).append(" minggu\n");
        hasil.append("  🗓️  ").append(selisihBulan).append(" bulan\n");
        hasil.append("  📊 ").append(selisihTahun).append(" tahun\n");
        
        return hasil.toString();
    }
    
    /**
     * Validasi input bulan
     * @param bulan bulan (1-12)
     * @return true jika valid
     */
    public boolean validasiBulan(int bulan) {
        return bulan >= 1 && bulan <= 12;
    }
    
    /**
     * Validasi input tahun
     * @param tahun tahun
     * @return true jika valid (antara 1900-2100)
     */
    public boolean validasiTahun(int tahun) {
        return tahun >= 1900 && tahun <= 2100;
    }
}
