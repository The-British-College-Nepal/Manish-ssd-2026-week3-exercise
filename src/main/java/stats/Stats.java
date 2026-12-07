
package stats;

import java.util.Arrays;

/**
 * Represents a collection of numbers and provides
 * statistical operations.
 *
 * @author Manish Kumar Yadav
 */
public class Stats {

	// Step 1.2: Encapsulate fields
	private int[] numbers;
	private int count;

	/**
	 * Creates a Stats object with the specified capacity.
	 *
	 * @param capacity maximum number of values
	 */
	public Stats(int capacity) {
		numbers = new int[capacity];
		count = 0;
	}

	/**
	 * Adds a value to the array.
	 *
	 * @param value the number to add
	 */
	public void addValue(int value) {
		numbers[count] = value;
		count++;
	}

	/**
	 * Returns the actual number of values added.
	 *
	 * @return number of added values
	 */
	public int getCount() {
		return this.count;
	}

	/**
	 * Finds the highest value.
	 *
	 * @return maximum value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMax() {
		if (count == 0) {
			throw new IllegalStateException("No values have been added");
		}

		int max = numbers[0];

		for (int i = 1; i < count; i++) {
			if (numbers[i] > max) {
				max = numbers[i];
			}
		}

		return max;
	}

	/**
	 * Finds the lowest value.
	 *
	 * @return minimum value
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMin() {
		if (count == 0) {
			throw new IllegalStateException("No values have been added");
		}

		int min = numbers[0];

		for (int i = 1; i < count; i++) {
			if (numbers[i] < min) {
				min = numbers[i];
			}
		}

		return min;
	}

	/**
	 * Calculates the total of all added values.
	 *
	 * @return sum of all values
	 */
	public int getTotal() {
		int total = 0;

		for (int i = 0; i < count; i++) {
			total += numbers[i];
		}

		return total;
	}

	/**
	 * Calculates the average of all added values.
	 *
	 * @return average as a double
	 * @throws IllegalStateException if no values have been added
	 */
	public double getAverage() {
		if (count == 0) {
			throw new IllegalStateException("No values have been added");
		}

		return (double) getTotal() / count;
	}

	@Override
	public String toString() {
		return Arrays.toString(Arrays.copyOf(numbers, count));
	}
}
