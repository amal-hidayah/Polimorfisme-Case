public class Main {
    public static void main(String[] args) {
        System.out.println("=== PENGUJIAN KELAS BANK (METHOD OVERLOADING) ===");
        Bank bankUmum = new Bank();
        bankUmum.sukuBunga();
        bankUmum.transferUang(500000, "1234567890");
        bankUmum.transferUang(250000, "0987654321", "Mandiri");
        bankUmum.transferUang(100000, "1122334455", "BRI", "Pembayaran SPP");

        System.out.println("\n=== PENGUJIAN KELAS BANK BNI (METHOD OVERRIDING) ===");
        BankBNI bni = new BankBNI();
        bni.sukuBunga();
        // Method overriding akan dipanggil, parameter "BRI" akan diabaikan dan diubah menjadi "BNI" di dalam method
        bni.transferUang(300000, "9988776655", "BRI"); 

        System.out.println("\n=== PENGUJIAN KELAS BANK BCA (METHOD OVERRIDING) ===");
        BankBCA bca = new BankBCA();
        bca.sukuBunga();
        // Method overriding akan dipanggil, parameter "Mandiri" akan diabaikan dan diubah menjadi "BCA" di dalam method
        bca.transferUang(750000, "5544332211", "Mandiri");
        
        System.out.println("\n=== PENGUJIAN BONUS CHALLENGE (BIAYA TRANSFER) ===");
        // Menguji metode superclass untuk cek biaya antar bank vs sesama bank
        int biayaAntarBank = bankUmum.hitungBiayaTransfer("BCA", "Mandiri");
        int biayaSesamaBank = bankUmum.hitungBiayaTransfer("BNI", "BNI");
        System.out.println("Biaya transfer BCA ke Mandiri: Rp" + biayaAntarBank);
        System.out.println("Biaya transfer BNI ke BNI: Rp" + biayaSesamaBank);
    }
}