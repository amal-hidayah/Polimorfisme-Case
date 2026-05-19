public class BankBCA extends Bank {

    // Overriding suku bunga khusus BCA
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BCA adalah: 4.5%");
    }

    // Overriding transferUang sesuai instruksi
    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        // Memastikan bank tujuan bernilai "BCA" sesuai instruksi
        bankTujuan = "BCA"; 
        
        String bankAsal = "BCA";
        int biayaAdmin = hitungBiayaTransfer(bankAsal, bankTujuan);
        int totalPotongan = jumlah + biayaAdmin;
        
        System.out.println("[BCA] Transfer Rp" + jumlah + " ke rekening " + rekeningTujuan + " (Bank: " + bankTujuan + ") diproses.");
        System.out.println("Biaya Transfer: Rp" + biayaAdmin + " | Total Saldo Terpotong: Rp" + totalPotongan);
    }
}