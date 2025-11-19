package h1;

public class H1_main {

	static int[] myArray = { 5, 246, 24, 4, 5, 12345, 5, 7426, 4527, 9 };

	public static void main(String[] args) {
		print(myArray);
		System.out.println("\n");

		for (int j = 1; j < myArray.length; j++) {
			for (int i = 0; i < myArray.length - j; i++) {
				int hilf = myArray[i];
				myArray[i] = myArray[i + 1];
				myArray[i + 1] = hilf;
			}
		}
		print(myArray);
	}

	public static void print(int[] array) { // Hilfsmethode um ein Array auszugeben
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}
	}
}
