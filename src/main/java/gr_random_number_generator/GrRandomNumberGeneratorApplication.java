package gr_random_number_generator;

import gr_random_number_generator.dto.Interval;
import gr_random_number_generator.service.RandomNumberGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

//@SpringBootApplication
public class GrRandomNumberGeneratorApplication {

	public static void main(String[] args) {
		//SpringApplication.run(GrRandomNumberGeneratorApplication.class, args);
		testMapping(
				new Interval(1, 5),
				List.of(),
				new int[]{1, 2, 3, 4, 5}
		);

		testMapping(
				new Interval(1, 10),
				List.of(new Interval(3, 5), new Interval(4, 7)),
				new int[]{1, 2, 8, 9, 10}
		);
	}

	private static void assertEquals(int expected, int actual) {
		if (expected != actual) {
			throw new AssertionError("Expected: " + expected + ", got: " + actual);
		}
	}

	private static void testMapping(
			Interval range,
			List<Interval> exclusions,
			int[] expected) {

		var generator = new RandomNumberGenerator(range, exclusions);

		for (int i = 0; i < expected.length; i++) {
			assertEquals(expected[i], generator.valueAt(i));
		}

		System.out.println("PASS");
	}
}
