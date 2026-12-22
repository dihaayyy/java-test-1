abstract class Rekening {
    private String nomor;
    private String nama;
    private long saldo;

    public Rekening(String nomor, String nama, long saldo) {
        this.nomor = nomor;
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
            System.out.println("Total saldo sekarang: " + getSaldo());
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
        System.out.println("Total saldo sekarang: " + getSaldo());
    }

    abstract double hitungBunga();
}
