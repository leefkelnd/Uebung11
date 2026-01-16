package h3;

import java.util.Arrays;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int[] mergeSort(int[] array) {

		// Basisfall:
		if (array.length <= 1) {
			return array;
		}

		// Array in zwei Hälften teilen:
		int mitte = array.length / 2;
		int[] links = Arrays.copyOfRange(array, 0, mitte);
		int[] rechts = Arrays.copyOfRange(array, mitte, array.length); // Startwert inklusiv, Endwert exklusiv

		// mergeSort (immer weiter teilen)
		links = mergeSort(links);
		rechts = mergeSort(rechts);

		// Hälften zusammenführen
		return merge(links, rechts);
	}

//Hilfsmethode merge zum Zusammenführen:

	public static int[] merge(int[] links, int[] rechts) {
		int[] ergebnis = new int[links.length + rechts.length];

		// Vergleichen beider Arrays und immer das kleinere nehmen:

		int i = 0, j = 0, k = 0;

		while (i < links.length && j < rechts.length) {
			if (links[i] <= rechts[j]) {
				ergebnis[k++] = links[i++];
			} else {
				ergebnis[k++] = rechts[j++];
			}
		}
		while (i < links.length) {
			ergebnis[k++] = links[i++];
		}
		while (j < rechts.length) {
			ergebnis[k++] = rechts[j++];
		}
		return ergebnis;
	}
}
