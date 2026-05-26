class Mobil extends Kendaraan {
    private int jumlahKursi;
    private String transmisi;

    public Mobil(String nama, String kondisi, double hargaSewa, int unit, int jumlahKursi, String transmisi) {
        super(nama, kondisi, hargaSewa, unit);
        this.jumlahKursi = jumlahKursi;
        this.transmisi = transmisi;
    }

    @Override
    double hitungBiaya(int hari) {
        double total = getHargaSewa() * hari;
        if (jumlahKursi > 5) {
            total += 700000;
        }
        return total;
    }

    @Override
    void infoTambahan() {
        System.out.println("Informasi Tambahan:");
        System.out.println("Jumlah Kursi : " + jumlahKursi);
        System.out.println("Transmisi    : " + transmisi);
    }
}
