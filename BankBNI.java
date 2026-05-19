public class BankBNI extends Bank {
    
    // Overriding suku bunga khusus BNI
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BNI adalah: 4%");
    }

    // Overriding transferUang sesuai instruksi
    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        // Memastikan bank tujuan bernilai "BNI" sesuai instruksi
        bankTujuan = "BNI"; 
        
        String bankAsal = "BNI";
        int biayaAdmin = hitungBiayaTransfer(bankAsal, bankTujuan);
        int totalPotongan = jumlah + biayaAdmin;
        
        System.out.println("[BNI] Transfer Rp" + jumlah + " ke rekening " + rekeningTujuan + " (Bank: " + bankTujuan + ") diproses.");
        System.out.println("Biaya Transfer: Rp" + biayaAdmin + " | Total Saldo Terpotong: Rp" + totalPotongan);
    }
}