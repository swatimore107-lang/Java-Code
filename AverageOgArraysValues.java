package datatypes;

public class AverageOgArraysValues {

	public static void main(String[] args) {

		double[] input = new double[5];
		input[0] = 10;
		input[1] = 20;
		input[2] = 30;
		input[3] = 40;
		input[4] = 50;
		double sum = 0;

		for (int i = 0; i < input.length; i++) {
			sum = sum + input[i];
			// 0+10=10 ,10+20=30, 30+30=60, 60+40=100, 100+50=150

			// System.out.println(sum);
		}
		System.out.println("Sum of Arrays Values: " + sum);
		double average = sum / input.length;
		System.out.println("The average of Array is: " + average);

	}

}
