package h2;

public class H2_main {

	private static long[] cache = new long[1000];

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		

	}
//Aufgabe a): rekursive Bestimmung

	public static long fibonacci(int n) {
		if (n <= 2) {
			return 1;
		} else {
			return fibonacci(n - 1) + fibonacci(n - 2);
		}
	}
//Aufgabe b): rekursive Bestimmung mit Array

	public static long fibonacciCached(int n) {
		if (n <= 2) {
			return 1;
		}
		if (cache[n] != 0) {
			return cache[n];
		} else {
			return fibonacciCached(n - 1) + fibonacciCached(n - 2);
		}
	}
//Aufgabe c) iterativ mit for-Schleife

	public static long fibonacciIterativ(int n) {
		if (n <= 2) {
			return 1;
		} else {
			long ergebnis;
			long folge[] = new long[1000];
			folge[0] = 1;
			folge[1] = 1;
			for (int i = 2; i < n; i++) {
				folge[i] = folge[i - 1] + folge[i - 2];
			}
			ergebnis = folge[n - 1];
			return ergebnis;

		}
	}
//Zeitmessung:

	public static void benchmark(int n) {

// a):
		long startA = System.nanoTime();
		long resultA = fibonacci(n);
		long endeA = System.nanoTime();
		System.out.println("Elapsed nanoseconds(fibonacci): " + (endeA - startA));
		System.out.println("result(fibonacci): " + resultA);

//b):
		long startB = System.nanoTime();
		long resultB = fibonacciCached(n);
		long endeB = System.nanoTime();
		System.out.println("Elapsed nanoseconds(fibonacciCached): " + (endeB - startB));
		System.out.println("result(fibonacciCached): " + resultB);

//c):
		long startC = System.nanoTime();
		long resultC = fibonacciIterativ(n);
		long endeC = System.nanoTime();
		System.out.println("Elapsed nanoseconds(fibonacciIterativ): " + (endeC - startC));
		System.out.println("result(fibonacciIterativ): " + resultC);
	}
}
