import java.math.BigDecimal;

@Deskripsi("Rekening tabungan pribadi")
public class RekeningTabungan extends Rekening {
    private static final BigDecimal BUNGA = new BigDecimal("0.02");
    public RekeningTabungan(String nama, long saldo) {
        super(nama, saldo);
    }

    @Override
    BigDecimal hitungBunga() {
        return BigDecimal.valueOf(getSaldo()).multiply(BUNGA);
    }
}
