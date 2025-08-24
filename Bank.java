//deklarasi class dengan var Bank
public class Bank {
    int saldo; //var saldo utk menyimpan jumlah saldo

    //konstruktor Bank dengan parameter saldo awal
    public Bank(int saldo) {
        this.saldo = saldo;  //isi variabel saldo dengan nilai dari parameter
    }

    //ini methpd untuk menyimpan uang
    public void simpanUang(int jumlah) {
        saldo = saldo + jumlah;  //menambahkan jumlah ke saldo
        System.out.println("----------------------------");
        System.out.println("Simpan uang     : Rp. " + jumlah);   
        System.out.println("Saldo saat ini  : Rp. " + saldo);
        System.out.println("----------------------------");
        System.out.println(); 
    }

    //ini method untuk mengambil uang
    public void ambilUang(int jumlah) {
        saldo = saldo - jumlah;  //mengurangi jumlah dari saldo
        System.out.println("Ambil uang      : Rp. " + jumlah);  
        System.out.println("Saldo saat ini  : Rp. " + saldo); 
        System.out.println("----------------------------");
        System.out.println(); 
        System.out.println("Terima kasih sudah menggunakan layanan Bank Manray >_<");
    }

    //method utk mendapatkan nilai saldo saat ini
    public int getSaldo() {
        return saldo;
    }
}
