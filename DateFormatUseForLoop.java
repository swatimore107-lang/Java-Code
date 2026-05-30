package datatypes;

public class DateFormatUseForLoop {

	public static void main(String[] args) {
		String input = "10 March 2026 20 53 46";

		String[] d = input.split(" ");

		String[] output = { "Todays date is: ", "Month is: ", "Year is: ", "Hour is: ", "min is: ", "sec is: " };

		for (int i = 0; i < d.length; i++) {
			System.out.println(output[i] + d[i]);
		}
	}

}
