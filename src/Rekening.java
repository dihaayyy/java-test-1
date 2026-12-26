import java.math.BigDecimal;
import java.util.Objects;

abstract class Rekening {
    private final String nomor;
    private String nama;
    private long saldo;
    private static int jumlahRekeningDibuat = 0;

    private Transaksi[] riwayat = new Transaksi[100];
    private int jumlahTransaksi = 0;

    private Notification notification;

    public Rekening(String nama, long saldo) {
        Objects.requireNonNull(nama, "Nama nasabah wajib diisi!");
        jumlahRekeningDibuat++;
        nomor = String.format("REK-%04d", jumlahRekeningDibuat);
        this.nama = nama;
        this.saldo = saldo;
    }

    public String getNomor() {
        return nomor;
    }

    public String getNama() {
        return nama;
    }

    public long getSaldo() {
        return saldo;
    }

    void setor(long jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Saldo yang anda masukkan tidak valid!");
        } else {
            System.out.println("Saldo berhasil ditambahkan sebanyak: " + jumlah);
            this.saldo = saldo + jumlah;
            catatTransaksi(JenisTransaksi.SETOR, jumlah);
            System.out.println("Total saldo sekarang: " + getSaldo());
            sendNotification("Setor " + jumlah + " berhasil. Saldo: " + saldo);
        }
    }

    void tarik(long jumlah) throws SaldoTidakCukupException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Saldo yang anda masukkan tidak valid!");
        }
        if (jumlah > saldo) {
            throw new SaldoTidakCukupException("Saldo tidak cukup. Saldo: " + getSaldo());
        }
        System.out.println("Saldo berkurang sebanyak: " + jumlah);
        this.saldo = saldo - jumlah;
        catatTransaksi(JenisTransaksi.TARIK, jumlah);
        System.out.println("Total saldo sekarang: " + getSaldo());
        sendNotification("Tarik " + jumlah + " berhasil. Saldo: " + saldo);
    }

    abstract BigDecimal hitungBunga();

    @Override
    public String toString() {
//        return super.toString();
        return "Rekening [ " + this.nomor + " - " + this.nama + ", " + "Saldo: " + this.saldo + "] ";
    }

    protected void kurangiSaldo(long jumlah) {
        saldo -= jumlah;
    }

    public static int jumlahRekening() {
        return jumlahRekeningDibuat;
    }

//    public void gantiNomor(String nomorBaru) {
//        this.nomor = nomorBaru;
//    }

    // Bedanya final dan static
    // Final - bilangan tersebut sudah bisa tidak diubah-ubah lagi (sudah fixed). Kalau ingin ...
    // Diubah lagi, mau tidak mau harus mengubahnya di deklarasi awal. Tidak bisa pakai setA()..
    // Kalau Static - Variabel tersebut jadi milik class, bukan milik masing-masing objek.
    // Static ditulis di level class di luar function (method), itu membuat 1 penghitung saja, ...
    // dan hitungan lain jadi nyambung.
    // Static final: gabungan - cuma ada satu di seluruh class dan tidak bisa diubah.

    public void cekMutasi() {
        for (int i = 0; i < jumlahTransaksi; i++) {
            Transaksi t = riwayat[i];
            System.out.println(t.jenis().getLabel() + " " + t.jumlah() + " | " + t.saldo());
        }
    }

    private void catatTransaksi(JenisTransaksi jenis, long jumlah) {
        Transaksi transaksiBaru = new Transaksi(jenis, jumlah, saldo);
        riwayat[jumlahTransaksi] = transaksiBaru;
        jumlahTransaksi++;
    }

    public void transfer(Rekening tujuan, long jumlah) throws SaldoTidakCukupException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari 0!");
        } else if (jumlah > saldo) {
            throw new SaldoTidakCukupException("Saldo tidak cukup!");
        } else {
            saldo -= jumlah;
            tujuan.saldo += jumlah;
            catatTransaksi(JenisTransaksi.TRANSFER_KELUAR, jumlah);
            sendNotification("Transfer keluar " + jumlah + " | Saldo : " + saldo);
            tujuan.catatTransaksi(JenisTransaksi.TRANSFER_MASUK, jumlah);
            tujuan.sendNotification("Transfer masuk " + jumlah + " | Saldo : " + tujuan.saldo);
        }
    }

    public void setNotification(Notification notification) {
        this.notification = notification;
    }

    private void sendNotification(String pesan) {
        if (notification != null) {
            notification.kirim(pesan);
        }
    }
}
