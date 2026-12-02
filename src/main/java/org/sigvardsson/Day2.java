package org.sigvardsson;

import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.joining;

public class Day2 {

	private static final char[] WAYPOINTS = "roygbv".toCharArray();
	private static final String ORDERED = "rvbgyo";

	public Day2(String input) {
		final var program = input.trim();

		int steps1 = countSteps(program);
		System.out.println(
				"Tests: " + test("obbvb") + ", " + test("roygbv") + ", " + test("vbgyor") + ", " + test("vvvvvv"));
		System.out.println("Dag 2 - Del 1: " + steps1 + " steg");

		// Del 2
		System.out.println("Tests: " + test(sort("vrvbvg")) + ", " + test(sort("groovyyoyo")) + ", " + test(
				sort("roygbvroygbvroygbv")));

		var maxDistanceProgram = sort(program);
		int steps2 = countSteps(maxDistanceProgram);
		System.out.println("Dag 2 - Del 2: " + steps2 + " steg");
	}

	private static int countSteps(String program) {
		return countSteps(program.toCharArray());
	}

	private static int countSteps(char[] program) {
		int steps = 0;
		int programPos = 0;
		for (int waypointIndex = 0; programPos < program.length; waypointIndex++) {
			boolean foundWaypoint = program[programPos] == WAYPOINTS[waypointIndex] && steps > 0;
			if (foundWaypoint) {
				programPos++;
			}

			if (programPos < program.length) {
				steps++;
			}

			// loop waypoints
			waypointIndex = waypointIndex == WAYPOINTS.length - 1 ? -1 : waypointIndex;
		}
		return steps;
	}

	private static String sort(String input) {
		return input.chars().boxed().sorted(comparing(ORDERED::indexOf)).map(Character::toString).collect(joining());
	}

	private static String test(String program) {
		return program + ": " + countSteps(program);
	}
}
