package h2;

public class H2_main {
	static int jahr = 2025;
	static boolean schalt = false;
	public static void main(String[] args) {
		if(jahr%400 == 0) {
			schalt = true;
		}
		else if(jahr%100 == 0) {
			schalt = false;
		}
		else if(jahr%4 == 0) {
			schalt = true;
		}
		else {
			schalt = false;
		}
		System.out.println(schalt);
	}
}
