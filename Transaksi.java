class Transaksi {
    private String petugas;
    private String pelanggan;
    private int JumlahTransaksi = 0;

    public Transaksi(String petugas, String pelanggan, int JumlahTransaksi) {
        this.petugas = petugas;
        this.pelanggan = pelanggan;
        this.JumlahTransaksi = JumlahTransaksi;
    }

    public void prosesSewa(Kendaraan kendaraan, int hari, String jenis) {
        System.out.println("----------------------------------");
        System.out.println("Transaksi " + JumlahTransaksi);
        System.out.println("----------------------------------");
        System.out.println("Petugas   : " + petugas);
        System.out.println("Pelanggan : " + pelanggan);
        System.out.println("Jenis     : " + jenis);
        System.out.println("Nama      : " + kendaraan.getNama());
        System.out.println("Kondisi   : " + kendaraan.getKondisi());
        System.out.println("Unit      : " + kendaraan.getUnit());
        System.out.println("Hari Sewa : " + hari);
        System.out.println();
        kendaraan.infoTambahan();
        System.out.println();
        
        if (hari < 0) {
            System.out.println("----------------------------------");
            System.out.println("Status Transaksi : Gagal");
            System.out.println("Alasan : Hari Tidak Valid");
            System.out.println("----------------------------------");
            System.out.println();
            return;
        }
        if (kendaraan.getUnit() <= 0) {
            System.out.println("----------------------------------");
            System.out.println("Status Transaksi : Gagal");
            System.out.println("Alasan : Unit Kendaraan Tidak Tersedia");
            System.out.println("----------------------------------");
            System.out.println();
            return;
        }
        if (!kendaraan.getKondisi().equalsIgnoreCase("Baik")) {
            System.out.println("----------------------------------");
            System.out.println("Status Transaksi : Gagal");
            System.out.println("Alasan : Kondisi Kendaraan Tidak Layak Digunakan");
            System.out.println("----------------------------------");
            System.out.println();
            return;
        }
        double total = kendaraan.hitungBiaya(hari);
        kendaraan.setUnit(kendaraan.getUnit() - 1);
        System.out.println("Status Transaksi : Berhasil");
        if (jenis.equalsIgnoreCase("Mobil")) {
            System.out.println("Keterangan       : Mobil berhasil disewa");
        } else {
            System.out.println("Keterangan       : Motor berhasil disewa");
        }

        System.out.println("Total Biaya      : Rp" + total);
        System.out.println("Sisa Unit        : " + kendaraan.getUnit());
        System.out.println("----------------------------------");
        System.out.println();
    }
}
