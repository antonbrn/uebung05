package h3;

public class H3_main {

	static int[][] einheiten = new int[2][15];
	static int[] ersteZeile = { 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
	static int input = 4279;

	public static void main(String[] args) {
		einheiten[0] = ersteZeile;

		int tempGeld = input;
		while (tempGeld > 0) {
			for (int i = 0; i < einheiten[0].length; i++) {
				if (tempGeld >= einheiten[0][i]) {
					einheiten[1][i] += 1;
					tempGeld -= einheiten[0][i];
					break;
				}
			}

		}
		
		print(einheiten);

	}

	// Hilfsmethode um den Array auf der console auszugeben
	public static void print(int[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {
				System.out.print(array[i][j] + ";\t");
			}
			System.out.println();
		}
	}
}
