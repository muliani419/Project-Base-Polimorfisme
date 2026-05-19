class Bank {
    
    public void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("Transfer Rp" + jumlah + " ke rekening " + rekeningTujuan);
        System.out.println("Biaya Transfer  : Rp0 (Sesama Bank Umum)\n");
    }

    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("Transfer Rp" + jumlah + " ke rekening " + rekeningTujuan + " (" + bankTujuan + ")");
        hitungBiayaTransfer(bankTujuan);
    }

    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        System.out.println("Transfer Rp" + jumlah + " ke rekening " + rekeningTujuan + " (" + bankTujuan + ")");
        System.out.println("Berita          : " + berita);
        hitungBiayaTransfer(bankTujuan);
    }

    public void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }

    protected void hitungBiayaTransfer(String bankTujuan) {
        int biaya = 6500;
        System.out.println("Biaya Transfer  : Rp" + biaya + "\n");
    }
}

class BankBNI extends Bank {
    
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BNI adalah: 4%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("Transaksi via BNI ke rekening " + rekeningTujuan + " (" + bankTujuan + ")");
    
        int biaya = 0;
        if (bankTujuan.equalsIgnoreCase("BNI")) {
            biaya = 0;
        } else {
            biaya = 6500;
        }
        
        System.out.println("Jumlah Transfer : Rp" + jumlah);
        System.out.println("Biaya Transfer  : Rp" + biaya);
        System.out.println("Total Potongan  : Rp" + (jumlah + biaya) + "\n");
    }
}

class BankBCA extends Bank {
    
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BCA adalah: 4.5%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("Transaksi via BCA ke rekening " + rekeningTujuan + " (" + bankTujuan + ")");
        
        int biaya = 0;
        if (bankTujuan.equalsIgnoreCase("BCA")) {
            biaya = 0; 
        } else {
            biaya = 6500; 
        }
        
        System.out.println("Jumlah Transfer : Rp" + jumlah);
        System.out.println("Biaya Transfer  : Rp" + biaya);
        System.out.println("Total Potongan  : Rp" + (jumlah + biaya) + "\n");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("===== PENGUJIAN CLASS BANK UMUM (OVERLOADING) =====");
        Bank bankUmum = new Bank();
        bankUmum.sukuBunga();
        System.out.println();
        bankUmum.transferUang(100000, "11112222");
        bankUmum.transferUang(250000, "33334444", "Mandiri");
        bankUmum.transferUang(500000, "55556666", "BRI", "Pembayaran SPP Semester 4");


        System.out.println("===== PENGUJIAN CLASS BANK BNI (OVERRIDING) =====");
        BankBNI bni = new BankBNI();
        bni.sukuBunga();
        System.out.println();
        bni.transferUang(150000, "00998877", "BNI");
        bni.transferUang(300000, "12312312", "BCA");


        System.out.println("===== PENGUJIAN CLASS BANK BCA (OVERRIDING) =====");
        BankBCA bca = new BankBCA();
        bca.sukuBunga();
        System.out.println();
        bca.transferUang(500000, "88889999", "BCA");
        bca.transferUang(200000, "77776666", "Mandiri");
    }
}
