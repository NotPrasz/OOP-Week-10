package week10;

public class Downcasting {
	public class CEO extends Pekerja {

	    public CEO() {}

	    public void tanyaIdentitas() {
	        System.out.println("Saya seorang CEO");
	    }

	    public void tanyaPendapatan() {
	        System.out.println("Pendapatan saya 100 juta per bulan");
	    }
	}
	public class main {

	    public static void main(String[] args) {

	        // contoh downcasting
	        CEO c = new CEO();
	        Pekerja p = new CEO();
	        c = (CEO)p;
	        c.tanyaPendapatan();
	    }
	}
