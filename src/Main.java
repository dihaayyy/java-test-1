public class Main {
    static void main(String[] args) {
        RekeningTabungan r = new RekeningTabungan( "Dihya", 500000);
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
    }
}