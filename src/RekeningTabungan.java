@Deskripsi("Rekening tabungan pribadi")
public class RekeningTabungan extends Rekening {
    private static final double BUNGA = 0.02;
    public RekeningTabungan(String nama, long saldo) {
        super(nama, saldo);
    }

    @Override
    double hitungBunga() {
        return getSaldo() * BUNGA;
    }
}
