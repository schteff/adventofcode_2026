package org.sigvardsson;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Day3Test {

	@Test
	void part1CornersOfWholeMap() {
		assertEquals("1", part1("""
				#...#
				.....
				.....
				.....
				#...#
				"""));
	}

	@Test
	void part1SquareAwayFromEdges() {
		assertEquals("1", part1("""
				.#..#
				.....
				.....
				.#..#
				.....
				"""));
	}

	@Test
	void part1AdjacentTrees() {
		assertEquals("1", part1("""
				.....
				.....
				.##..
				.##..
				.....
				"""));
	}

	@Test
	void part1DenseMap() {
		assertEquals("1", part1("""
				#.###
				.##.#
				##.##
				.#.#.
				.##.#
				"""));
	}

	@Test
	void part1NestedSquares() {
		assertEquals("2", part1("""
				#..#
				.##.
				.##.
				#..#
				"""));
	}

	@Test
	void part1SquaresSharingACorner() {
		assertEquals("2", part1("""
				#...#
				.....
				..#.#
				.....
				#.#.#
				"""));
	}

	@Test
	void part1OverlappingSquares() {
		assertEquals("2", part1("""
				#...#..
				.......
				..#...#
				.......
				#...#..
				.......
				..#...#
				"""));
	}

	@Test
	void part1TwoSeparateSquares() {
		assertEquals("2", part1("""
				.##..
				.##.#
				.....
				#.##.
				..##.
				"""));
	}

	@Test
	void part1GridOfTrees() {
		assertEquals("5", part1("""
				#.#.#
				.....
				#.#.#
				.....
				#.#.#
				"""));
	}

	@Test
	void part1FullForest() {
		assertEquals("30", part1("""
				#####
				#####
				#####
				#####
				#####
				"""));
	}

	@Test
	void part2CornersOfWholeMap() {
		assertEquals("1", part2("""
				#...#
				.....
				.....
				.....
				#...#
				"""));
	}

	@Test
	void part2SquareTiltedClockwise() {
		assertEquals("1", part2("""
				.#...
				....#
				.....
				#....
				...#.
				"""));
	}

	@Test
	void part2Diamond() {
		assertEquals("1", part2("""
				..#..
				.....
				#...#
				.....
				..#..
				"""));
	}

	@Test
	void part2SquareTiltedCounterclockwise() {
		assertEquals("1", part2("""
				....#..
				.......
				#......
				.......
				......#
				.......
				..#....
				"""));
	}

	@Test
	void part2GridOfTrees() {
		assertEquals("6", part2("""
				#..#..#
				.......
				.......
				#..#..#
				.......
				.......
				#..#..#
				"""));
	}

	@Test
	void part2TiltedGridOfTrees() {
		assertEquals("6", part2("""
				..#....
				....#..
				.#....#
				...#...
				#....#.
				..#....
				....#..
				"""));
	}

	@Test
	void part2DenseMap() {
		assertEquals("5", part2("""
				#.###
				.##.#
				##.##
				.#.#.
				.##.#
				"""));
	}

	@Test
	void part2FullForest() {
		assertEquals("196", part2("""
				#######
				#######
				#######
				#######
				#######
				#######
				#######
				"""));
	}

	private static String part1(String map) {
		return Answers.of(() -> new Day3(map)).part1();
	}

	private static String part2(String map) {
		return Answers.of(() -> new Day3(map)).part2();
	}
}
