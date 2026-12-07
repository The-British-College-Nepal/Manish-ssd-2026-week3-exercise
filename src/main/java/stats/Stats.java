
package stats;

/**
 * Calculates statistical metrics from a dynamic collection of integer values.
 *
 * @author Manish Kumar Yadav
 */
public class Stats {

	/** Array used to store integer values. */
	private int[] numbers;

	/** Number of values currently stored in the array. */
	private int count;

	/**
	 * Constructs a Stats object with a specified maximum capacity.
	 *
	 * @param capacity the maximum number of integer values that can be stored
	 */
	public Stats(int capacity) {
		numbers = new int[capacity];
		count = 0;
	}

	/**
	 * Adds an integer value to the collection.
	 *
	 * @param value the integer value to be added
	 * @throws IllegalStateException if the array has reached its capacity
	 */
	public void addValue(int value) {
		if (count >= numbers.length) {
			throw new IllegalStateException("Array capacity has been reached.");
		}

		numbers[count] = value;
		count++;
	}

	/**
	 * Returns the number of values currently stored.
	 *
	 * @return the number of added values
	 */
	public int getCount() {
		return count;
	}

	/**
	 * Calculates the sum of all added values.
	 *
	 * @return the total sum of stored values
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
	 * @return the average of stored values as a double
	 * @throws IllegalStateException if no values have been added
	 */
	public double getAverage() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added to calculate statistics."
			);
		}

		int total = getTotal();

		return total / (double) count;
	}

	/**
	 * Finds the maximum value in the collection.
	 *
	 * @return the largest stored integer
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMax() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added to calculate statistics."
			);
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
	 * Finds the minimum value in the collection.
	 *
	 * @return the smallest stored integer
	 * @throws IllegalStateException if no values have been added
	 */
	public int getMin() {
		if (count == 0) {
			throw new IllegalStateException(
					"No values have been added to calculate statistics."
			);
		}

		int min = numbers[0];

		for (int i = 1; i < count; i++) {
			if (numbers[i] < min) {
				min = numbers[i];
			}
		}

		return min;
	}
}
