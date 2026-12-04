package org.sigvardsson;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Day1Test {

	private static final String EXAMPLE = """
			57
			57
			55
			57
			76
			78
			57
			45
			43
			78
			43
			76
			43
			78
			57
			45
			57
			76
			43
			43
			76
			""";

	@Test
	void part1Example() {
		assertEquals("186276", Answers.of(() -> new Day1(EXAMPLE)).part1());
	}

	@Test
	void puzzleInput() {
		var input = PuzzleInput.read(1);
		var answers = Answers.of(() -> new Day1(input));
		assertEquals("273992372", answers.part1());
		assertEquals("100606968", answers.part2());
	}
}
