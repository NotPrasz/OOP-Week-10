package week10;

import java.util.ArrayList;
import java.util.Scanner;

public class Assignment {
	
	// ================== MAIN METHOD ==================
	public static void main(String[] args) {
		new Assignment().menu(); // Running menu
	}
	
	Scanner in = new Scanner(System.in);
	Barang[] listBarang = new Barang[50];
	ArrayList<Order> pesanan = new ArrayList<>();
	int index = 0;

	// ================== KONSTRUKTOR (DATA AWAL) ==================
	public Assignment() {
		listBarang[index++] = new Handphone("H01", "Samsung Note 9 Hitam", 13000000, 10, "Hitam");
		listBarang[index++] = new Voucher("V01", "Google Play", 20000, 100, 0.1);
	}

	// ================== MENU UTAMA ==================
	void menu(){
		while(true){
			System.out.println("\n---------Menu Toko Voucher & HP----------");
			System.out.println("1. Pesan Barang");
			System.out.println("2. Lihat Pesanan");
			System.out.println("3. Barang Baru");
			System.out.print("Pilihan : ");
			int pilih = cekInt();

			switch(pilih){
				case 1 -> pesanBarang();
				case 2 -> tampilPesanan();
				case 3 -> inputBarang();
				default -> System.out.println("Pilihan tidak valid!");
			}
		}
	}

	// ================== INPUT BARANG BARU ==================
	void inputBarang() {
		System.out.print("Voucher / Handphone (V/H): ");
		char j = in.next().toLowerCase().charAt(0);

		System.out.print("ID       : ");
		String id = in.next();
		System.out.print("Nama     : ");
		String nama = in.next();
		System.out.print("Harga    : ");
		int harga = cekInt();
		System.out.print("Stok     : ");
		int stok = cekInt();

		if(j=='h'){
			System.out.print("Warna    : ");
			String warna = in.next();
			listBarang[index++] = new Handphone(id,nama,harga,stok,warna);
			System.out.println("Handphone berhasil ditambahkan!");
		}
		else if(j=='v'){
			System.out.print("PPN      : ");
			double ppn = in.nextDouble();
			listBarang[index++] = new Voucher(id,nama,harga,stok,ppn);
			System.out.println("Voucher berhasil ditambahkan!");
		}
		else System.out.println("Input tipe barang salah!");
	}

	// ================== PESAN BARANG ==================
	void pesanBarang(){
		System.out.println("\nDaftar Barang Toko Voucher & HP");
		for(int i=0;i<index;i++){
			listBarang[i].display();
			System.out.println("----------------------------------");
		}

		System.out.print("Pesan Barang (ID) : ");
		String id = in.next();

		Barang temp = null;
		for(int i=0;i<index;i++){
			if(listBarang[i].getId().equalsIgnoreCase(id)){
				temp = listBarang[i];
				break;
			}
		}

		if(temp==null){
			System.out.println("Barang tidak ditemukan!");
			return;
		}

		System.out.print("Masukkan Jumlah : ");
		int jml = cekInt();

		if(jml > temp.getStok()){
			System.out.println("Stok tidak cukup!");
			return;
		}

		pesanan.add(new Order(temp,jml));
		temp.setStok(temp.getStok()-jml);

		System.out.print("Masukkan jumlah uang : ");
		int uang = cekInt();

		System.out.println("Pesanan berhasil dibuat!");
	}

	// ================== CEK LIHAT PESANAN ==================
	void tampilPesanan(){
		System.out.println("\n===== DAFTAR PESANAN =====");
		if(pesanan.isEmpty()){
			System.out.println("Belum ada pesanan!");
			return;
		}
		for(Order o : pesanan) o.tampil();
	}

	// ================== VALIDASI INPUT ANGKA ==================
	int cekInt() {
		while(!in.hasNextInt()){
			System.out.print("Input harus angka! Masukkan ulang : ");
			in.next();
		}
		return in.nextInt();
	}
}

/* ============================= CLASS BARANG ============================= */
class Barang {
	protected String id;
	protected String nama;
	protected int harga;
	protected int stok;

	public Barang(String id, String nama, int harga, int stok) {
		this.id = id;
		this.nama = nama;
		this.harga = harga;
		this.stok = stok;
	}

	public String getId() { return id; }
	public String getNama() { return nama; }
	public int getHarga() { return harga; }
	public int getStok() { return stok; }
	public void setStok(int s) { this.stok = s; }

	public void display() {
		System.out.println("ID    : " + id);
		System.out.println("Nama  : " + nama);
		System.out.println("Stok  : " + stok);
		System.out.println("Harga : " + harga);
	}
}

/* ============================= HANDPHONE ============================= */
class Handphone extends Barang {
	private String warna;

	public Handphone(String id, String nama, int harga, int stok, String warna) {
		super(id, nama, harga, stok);
		this.warna = warna;
	}

	@Override
	public void display() {
		super.display();
		System.out.println("Warna : " + warna);
	}
}

/* ============================= VOUCHER ============================= */
class Voucher extends Barang {
	private double ppn;

	public Voucher(String id, String nama, int harga, int stok, double ppn) {
		super(id, nama, harga, stok);
		this.ppn = ppn;
	}

	@Override
	public void display() {
		super.display();
		System.out.println("PPN   : " + ppn);
	}
}

/* ============================= ORDER ============================= */
class Order {
	private Barang barang;
	private int jumlah;
	private int total;

	public Order(Barang barang, int jumlah) {
		this.barang = barang;
		this.jumlah = jumlah;
		this.total = barang.getHarga() * jumlah;
	}

	public void tampil() {
		System.out.println(jumlah + " x " + barang.getNama() + " | Total: Rp" + total);
	}
}
