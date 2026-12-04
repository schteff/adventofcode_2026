package org.sigvardsson;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class Day2Test {

	@ParameterizedTest
	@CsvSource({ "obbvb, 16", "roygbv, 11", "vbgyor, 30", "vvvvvv, 35" })
	void part1Examples(String program, String distance) {
		assertEquals(distance, Answers.of(() -> new Day2(program)).part1());
	}

	@ParameterizedTest
	@CsvSource({ "rybryb, 32", "vrvbvg, 33", "groovyyoyo, 55", "roygbvroygbvroygbv, 103" })
	void part2Examples(String program, String distance) {
		assertEquals(distance, Answers.of(() -> new Day2(program)).part2());
	}

	@Test
	void puzzleInput() {
		var input = PuzzleInput.read(2);
		var answers = Answers.of(() -> new Day2(input));
		assertEquals("3529", answers.part1());
		assertEquals("5815", answers.part2());
	}
}
