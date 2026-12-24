public class Pemanasan {
    static void main(String[] args) {
        soal4();
    }

    static void soal1() {
        int saldo = 1500000;
        double bunga = 0.025;

        var nominalBunga = saldo * bunga;
        System.out.println("Bunga: " + nominalBunga);

        long saldoAkhir = (long) (saldo + nominalBunga);
        System.out.println("Saldo Akhir: " + saldoAkhir);
    }

    static void soal2() {
        int pilihan = 4;

        switch (pilihan) {
            case 1:
                System.out.println("Anda memilih: Setor Tunai");
                break;
            case 2:
                System.out.println("Anda memilih: Tarik Tunai");
                break;
            case 3:
                System.out.println("Anda memilih: Cek Saldo");
                break;
            case 4:
                System.out.println("Anda memilih: Keluar");
                break;
            default:
                System.out.println("Pilihan tidak valid");
        }
    }

    static void soal3() {
        int[] mutasi = {500000, -200000, -50000, 1000000, -300000};

        long saldo = 0;
        long totalSetor = 0;
        long totalTarik = 0;

        for (var angka : mutasi) {
            saldo += angka;
            if (angka > 0) {
                totalSetor = angka + totalSetor;
                System.out.println("Setor: " + angka + " | " + "Saldo: " + saldo);
            } else {
                totalTarik += Math.abs(angka);
                System.out.println("Tarik: " + Math.abs(angka) + " | " + "Saldo: " + saldo);
            }
        }
        System.out.println("Total Setor: " + totalSetor);
        System.out.println("Total Tarik: " + totalTarik);
    }

    static String samarkan(String nomor) {
        int jumlahBintang = nomor.length() - 4;

        String hasil = "*".repeat(jumlahBintang) + nomor.substring(jumlahBintang);
        return hasil;
    };

    static void soal4() {
        System.out.println(samarkan("1234567890"));
        System.out.println(samarkan("12345"));

    }
}
