class Motor extends Kendaraan {
    private String jenisMotor;

    public Motor(String nama, String kondisi, double hargaSewa, int unit, String jenisMotor) {
        super(nama, kondisi, hargaSewa, unit);
        this.jenisMotor = jenisMotor;
    }

    @Override
    double hitungBiaya(int hari) {
        double total = getHargaSewa() * hari;
        if (jenisMotor.equalsIgnoreCase("Sport")) {
            total += 150000;
        }
        return total;
    }

    @Override
    void infoTambahan() {
        System.out.println("Informasi Tambahan:");
        System.out.println("Jenis Motor : " + jenisMotor);
    }
}