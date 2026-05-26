abstract class Kendaraan {
    private String nama;
    private String kondisi;
    private double hargaSewa;
    private int unit;

    public Kendaraan(String nama, String kondisi, double hargaSewa, int unit) {
        this.nama = nama;
        this.kondisi = kondisi;
        this.hargaSewa = hargaSewa;
        this.unit = unit;
    }
    public String getNama() {
        return nama;
    }
    public String getKondisi() {
        return kondisi;
    }
    public double getHargaSewa() {
        return hargaSewa;
    }
    public int getUnit() {
        return unit;
    }
    public void setUnit(int unit) {
        this.unit = unit;
    }

    abstract double hitungBiaya(int hari);
    abstract void infoTambahan();
}
