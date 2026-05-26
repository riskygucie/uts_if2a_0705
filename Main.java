
public class Main {

    public static void main(String[] args) {
 Mobil Avanza = new Mobil("Toyota Avanza", "Baik", 500000, 3, 7, "Manual");
 Mobil Brio = new Mobil("Honda Brio", "Baik", 300000, 0, 5, "Matic");
 Motor Beat = new Motor("Honda Beat", "Baik", 80000, 5, "Matic");
 Motor R15 = new Motor("Yamaha R15", "Rusak", 150000, 2, "Sport");
   

        Transaksi t1 = new Transaksi("Rina", "Andi", 1);
        t1.prosesSewa(Avanza, 2, "Mobil");
        
        Transaksi t2 = new Transaksi("Rina", "Budi", 2);
        t2.prosesSewa(Beat, 3, "Motor");
        
        Transaksi t3 = new Transaksi("Rina", "Citra", 3);
        t3.prosesSewa(Brio, 2, "Mobil");
        
        Transaksi t4 = new Transaksi("Rina", "Dina", 4);
        t4.prosesSewa(R15, 2, "Motor");   

    }
}




