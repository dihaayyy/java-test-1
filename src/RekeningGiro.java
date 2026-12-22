public class RekeningGiro extends Rekening {
    private static  final double BUNGA = 0.005;
    public RekeningGiro(String nomor, String nama, long saldo) {
        super(nomor, nama, saldo);
    }

    @Override
    double hitungBunga() {
        if (getSaldo() > 10000000) {
        return getSaldo() * BUNGA;
        } else {
            return 0;
        }
    }
}
