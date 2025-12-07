package week10;

public class FinalKeyword {
	// Kelas induk dengan metode final
	public class a {
	    final void method1() {
	        System.out.println("This is a final method.");
	    }
	}
	// Kelas turunan yang mencoba override method1
	public class b extends a {
	    void method1() {
	        // Compile-error! We can not override
	        System.out.println("Illegal!");
	    }
	}
