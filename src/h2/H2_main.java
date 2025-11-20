package h2;

public class H2_main {

	static int n = 3456;
	static int digits = 0;
	static int[] a = new int[9];

	public static void main(String[] args) {
		String hilf = "" + n;
		digits = hilf.length();

		int tempZahl = n;

		int i = 0;
		while (i < digits) {
			int potenz = 10;
			for (int j = 0; j < i; j++) {
				potenz *= 10;
			}
			a[8 - i] = (tempZahl % potenz) / (potenz / 10);
			i++;
		}

		System.out.println("Anzahl: " + digits + "\n");
		print(a);
	}

	// Hilfsmethode um ein Array auf der console auszugeben
	public static void print(int[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}
	}
}
