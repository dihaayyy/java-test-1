public class StrukPrinter implements AutoCloseable {

    public void cetak(String isi) {
        System.out.println("Struk: " + isi);
    }

    @Override
    public void close() {
        System.out.println("--- Struk Ditutup ---");
    }
}
