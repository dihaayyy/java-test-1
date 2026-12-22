public class RekeningTabungan extends Rekening {
    private static final double BUNGA = 0.02;
    public RekeningTabungan(String nomor, String nama, long saldo) {
        super(nomor, nama, saldo);
    }

    @Override
    double hitungBunga() {
        return getSaldo() * BUNGA;
    }
}
