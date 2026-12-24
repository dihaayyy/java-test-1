public enum JenisTransaksi {
    SETOR ("Setor Tunai"),
    TARIK ("Tarik Tunai"),
    TRANSFER_MASUK ("Transfer Masuk"),
    TRANSFER_KELUAR ("Transfer Keluar");

    public final String label;

    private JenisTransaksi(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
