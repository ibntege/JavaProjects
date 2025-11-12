import java.util.*;

public class Recursion {

	public static void main(String[] args) {
		shell();
	}

	// Method to generate the pattern
	public static String pattern(int n) {

		if (n < 1) {
			return "Argument must be >= 1";
		}
		if (n == 1) { // Base case
			return " 1";
		}
		// Recursive call
		String result = pattern(n - 1) + " " + n + pattern(n - 1);
		return result;
	}

	// Method to generate the hourglass
	public static String hourglass(int n) {
		if (n < 1) {
			return "Argument must be greater than or equal to 1";
		}
		return hourglassHelper(n, 0);
	}

	// Helper method for hourglass
	private static String hourglassHelper(int s, int e) {
		if (s <= 0) {
			return ""; // No more stars to print
		}
		String top = printMany(e, " ") + printMany(s, "* ") + "\n";
		String bottom = hourglassHelper(s - 1, e + 1) + top;
		return top + bottom;
	}

	// Recursive method to print a string multiple times
	private static String printMany(int count, String s) {
		if (count <= 0) {
			return "";
		}
		return s + printMany(count - 1, s);
	}

	// Method to format numbers with commas
	public static String commas(long n) {
		if (n < 0) {
			return "-" + commas(-n);
		}
		if (n < 1000) {
			return String.valueOf(n);
		}
		long remainder = n % 1000;
		String formattedRemainder = String.format("%03d", remainder);
		return commas(n / 1000) + "," + formattedRemainder;
	}

	// Interactive shell for testing
	public static void shell() {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.print("==> ");
			String version = sc.next();
			if (version.equals("pattern")) {
				System.out.println(pattern(sc.nextInt()));
			} else if (version.equals("hourglass")) {
				System.out.print(hourglass(sc.nextInt()));
			} else if (version.equals("commas")) {
				System.out.println(commas(sc.nextLong()));
			} else if (version.equals("exit")) {
				break;
			} else {
				System.out.println("Available commands:");
				System.out.println("  pattern <n>");
				System.out.println("  hourglass <n>");
				System.out.println("  commas <n>");
				System.out.println("  exit");
			}
		}
		sc.close();
	}

}
