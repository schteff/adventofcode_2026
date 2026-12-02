package org.sigvardsson;

import static java.util.Comparator.reverseOrder;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toSet;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeMap;

public class Day1 {

	public Day1(String input) {
		List<Integer> ids = input.lines().map(Integer::parseInt).toList();

		var groupedByCount = ids.stream().collect(groupingBy(nr -> getCount(nr, ids), TreeMap::new, toSet()));

		var maxCounts = groupedByCount.keySet().stream().sorted(reverseOrder()).limit(3).toList();
		Optional<Integer> part1Result = maxCounts.stream()
				.flatMap(count -> groupedByCount.get(count).stream())
				.limit(3)
				.reduce((a, b) -> a * b);
		part1Result.ifPresent(sum -> System.out.println("Dag 1 - Del 1: " + sum));

		var minCounts = groupedByCount.keySet().stream().sorted().limit(3).toList();
		var part2Result = minCounts.stream()
				.flatMap(count -> groupedByCount.get(count).stream())
				.limit(3)
				.reduce((a, b) -> a * b);
		part2Result.ifPresent(sum -> System.out.println("Dag 1 - Del 2: " + sum));
	}

	private static long getCount(Integer nr, List<Integer> input) {
		return input.stream().filter(nr2 -> Objects.equals(nr, nr2)).count();
	}
}
