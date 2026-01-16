package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int log2Rekursiv(int a) {
		if (a == 1) {
			return 0;
		} else {
			return 1 + log2Rekursiv(a / 2);
		}

	}

	public static int log2Iterativ(int a) {
		if (a == 1) {
			return 0;
		} else {
			int i = 1;
			while (a / 2 != 1) {
				a /= 2;
				i++;
			}

			return i;
		}
	}
}