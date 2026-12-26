import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

public class Main {
    static void main(String[] args) {
        RekeningTabungan r = new RekeningTabungan( "Dihya", 500000);

        r.setNotification(new Notification() {
            @Override
            public void kirim(String pesan) {
                System.out.println("[Notification] " + pesan);
            }
        });


        System.out.println(r.getSaldo());
        r.setor(200000);
        System.out.println(r.getSaldo());

        try {
            r.tarik(500000);
        } catch (SaldoTidakCukupException e) {
            System.out.println(e.getMessage());
        }

        try {
            r.tarik(800000);
        } catch (SaldoTidakCukupException e) {
            System.out.println(e.getMessage());
        }

        Rekening[] daftar = {
                new RekeningTabungan( "Sari", 5000000),
                new RekeningGiro( "Budi", 20000000),
                new RekeningGiro( "Rina", 8000000)
        };

        for (Rekening individu : daftar) {
            System.out.println(individu.getNama() + " : " + individu.hitungBunga());
        }

        System.out.println(r.toString());

        for (Rekening individu: daftar) {
            System.out.println(individu.toString());
        }

        for (Rekening individu : daftar) {
            if (individu instanceof BiayaAdmin admin) {
                var saldoSebelum = individu.getSaldo();
                admin.potongBiaya();
                System.out.println(individu.getNama() + ": " + saldoSebelum + " -> " + individu.getSaldo());
            } else {
                System.out.println(individu.getNama() + ": Tidak kena biaya");
            }
        }

        for (Rekening individu : daftar) {
            System.out.println(individu);
        }

        System.out.println("Jumlah Rekening: " + Rekening.jumlahRekening());
        System.out.println(JenisTransaksi.SETOR.getLabel());
        r.cekMutasi();

        Rekening sari = daftar[0];

        sari.setNotification(new Notification() {
            @Override
            public void kirim(String pesan) {
                System.out.println("[EMAIL] " + pesan);
            }
        });

        try {
            r.transfer(sari, 100000);
            System.out.println("Transfer 100rb berhasil!");
        } catch (SaldoTidakCukupException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Dihya: " + r.getSaldo());
        System.out.println("Sari: " + sari.getSaldo());

        r.cekMutasi();
        sari.cekMutasi();

        try {
            r.transfer(sari, 10000);
            System.out.println("Transfer berhasil!");
        } catch (SaldoTidakCukupException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Transaksi selesai diproses");
        }

        try (StrukPrinter struk = new StrukPrinter()) {
            r.transfer(sari, 10000);
            struk.cetak("Transfer 100000 ke " + sari.getNomor());
        } catch (SaldoTidakCukupException e) {
            System.out.println(e.getMessage());
        }

        Deskripsi deskripsiGiro = RekeningGiro.class.getAnnotation(Deskripsi.class);
        System.out.println("Rekening Giro: " + deskripsiGiro.value());

        Deskripsi deskripsiTabungan = RekeningTabungan.class.getAnnotation(Deskripsi.class);
        System.out.println("Rekening Tabungan: " + deskripsiTabungan.value());

        int[] mutasi = {500000, -200000, -50000, 1000000, -300000};
        System.out.println(mutasi);
        System.out.println(Arrays.toString(mutasi));

        Arrays.sort(mutasi);
        System.out.println(Arrays.toString(mutasi));

        Arrays.sort(daftar, new Comparator<Rekening>() {
            @Override
            public int compare(Rekening a, Rekening b) {
                return Long.compare(a.getSaldo(), b.getSaldo());
            }
        });

        for (Rekening individu : daftar) {
            System.out.println(individu);
        }

        try {
            new RekeningTabungan(null, 100000);
        } catch (NullPointerException exception) {
            System.out.println(exception.getMessage());
        }

        String norekA = null;
        String norekB = "REK-0001";
        System.out.println(Objects.equals(norekA, norekB));

        System.out.println(Rekening.jumlahRekening());
    }
}