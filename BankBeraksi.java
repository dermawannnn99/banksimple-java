//deklarasi class dengan var BankBeraksi
public class BankBeraksi {
    //method utama yang akan dijalankan pertama kali
    public static void main(String[] args) {
        //membuat object bankku dari class Bank, dengan saldo awal 100000 (sesuai dgn soal)
        Bank bankku = new Bank(100000);

        System.out.println("=============================");
        System.out.println("Selamat Datang di Bank Manray");
        System.out.println("=============================");
        //menampilkan saldo awal menggunakan lalu memanggil method getSaldo()
        System.out.println("Saldo saat ini  : Rp. " + bankku.getSaldo());
        System.out.println();
        
        //simpan uang sebesar 500000
        bankku.simpanUang(500000);
        //ambil uang sebesar 150000
        bankku.ambilUang(150000);
    }
}
