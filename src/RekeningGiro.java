import java.math.BigDecimal;
import java.math.RoundingMode;

@Deskripsi("Rekening tabungan Giro - untuk bisnis")
public class RekeningGiro extends Rekening implements BiayaAdmin {
    private static  final BigDecimal BUNGA = new BigDecimal("0.005");
    private static final long BIAYA_ADMIN = 15_000;
    public RekeningGiro(String nama, long saldo) {
        super(nama, saldo);
    }

    @Override
    BigDecimal hitungBunga() {
        if (getSaldo() > 10_000_000) {
        return BigDecimal.valueOf(getSaldo()).multiply(BUNGA).setScale(2, RoundingMode.HALF_UP);
        } else {
            return BigDecimal.ZERO.setScale(2);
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
