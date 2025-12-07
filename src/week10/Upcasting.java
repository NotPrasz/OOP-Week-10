package week10;

public class Upcasting {
	public class Pekerja {
	    public Pekerja() {}

	    public void tanyaIdentitas() {
	        System.out.println("Saya pekerja biasa");
	    }
	}
	public class CEO extends Pekerja {
	    public CEO() {}

	    public void tanyaIdentitas() {
	        System.out.println("Saya seorang CEO");
	    }
	}
	public class Karyawan extends Pekerja {
	    public Karyawan() {}

	    public void tanyaIdentitas() {
	        System.out.println("Saya seorang Karyawan");
	    }
	}
	public class main {

	    public static void main(String[] args) {
	        Pekerja pekerja = new Pekerja();
	        pekerja.tanyaIdentitas();

	        // contoh upcasting
	        pekerja = new CEO();
	        pekerja.tanyaIdentitas();

	        // contoh upcasting
	        Karyawan karyawan = new Karyawan();
	        pekerja = (Pekerja)karyawan;
	        pekerja.tanyaIdentitas();
	    }
	    
