@Deskripsi("Rekening tabungan Giro - untuk bisnis")
public class RekeningGiro extends Rekening implements BiayaAdmin {
    private static  final double BUNGA = 0.005;
    private static final long BIAYA_ADMIN = 15_000;
    public RekeningGiro(String nama, long saldo) {
        super(nama, saldo);
    }

    @Override
    double hitungBunga() {
        if (getSaldo() > 10000000) {
        return getSaldo() * BUNGA;
        } else {
            return 0;
        }
    }

    @Override
    public long biayaBulanan() {
        return BIAYA_ADMIN;
    }

    @Override
    public void potongBiaya() {
        kurangiSaldo(biayaBulanan());
    }

    @Override
    public String toString() {
        return super.toString() + "[GIRO]";
    }
}
