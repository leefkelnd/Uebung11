package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(gleitKommaRekursiv(2.5, 3));
	}
	public static double gleitKommaRekursiv(double a, int b) {
		if (b == 0) {return 1;}
		return a*gleitKommaRekursiv(a,b-1);
	
	}
	public static double gleitKommaIterativ(double a, int b) {
		double result=1;
		for(int i=1; i<=b; i++) {
			result*=a;
		}
		return result;
	}
}
