public class Bank {
    
    // a.1. Method Overloading 1: Transfer ke rekening lain (sesama bank default)
    public void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("Transfer Rp" + jumlah + " ke rekening " + rekeningTujuan + " berhasil.");
    }

    // a.2. Method Overloading 2: Transfer ke rekening lain di bank berbeda
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("Transfer Rp" + jumlah + " ke rekening " + rekeningTujuan + " (Bank: " + bankTujuan + ") berhasil.");
    }

    // a.3. Method Overloading 3: Transfer dengan tambahan berita
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        System.out.println("Transfer Rp" + jumlah + " ke rekening " + rekeningTujuan + " (Bank: " + bankTujuan + ") berhasil.");
        System.out.println("Berita: " + berita);
    }

    // a.4. Method sukuBunga standar
    public void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }

    // Bonus Challenge: Fitur menghitung biaya transfer berdasarkan bank tujuan
    public int hitungBiayaTransfer(String bankAsal, String bankTujuan) {
        if (bankAsal.equalsIgnoreCase(bankTujuan)) {
            return 0; // Bebas biaya untuk sesama bank
        } else {
            return 6500; // Biaya admin antar bank
        }
    }
}