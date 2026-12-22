public class Main {
    static void main(String[] args) {
        RekeningTabungan r = new RekeningTabungan("001", "Dihya", 500000);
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
                new RekeningTabungan("002", "Sari", 5000000),
                new RekeningGiro("003", "Budi", 20000000),
                new RekeningGiro("004", "Rina", 8000000)
        };

        for (Rekening individu : daftar) {
            System.out.println(individu.getNama() + " : " + individu.hitungBunga());
        }
    }
}