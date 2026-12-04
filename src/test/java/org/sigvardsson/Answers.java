package org.sigvardsson;

import static java.nio.charset.StandardCharsets.UTF_8;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.regex.Pattern;

/**
 * The answers a day prints on its {@code Dag N - Del M: ...} lines. The answer is the last number on the line, so
 * {@code Dag 2 - Del 1: 3529 steg} and {@code Dag 3 - Del 2: 5 straight squares and 2 skewed squares. Total: 7} both
 * work. A part the day did not print is {@code null}.
 */
record Answers(String part1, String part2) {

	private static final Pattern ANSWER_LINE = Pattern.compile("^Dag \\d+ - Del ([12]):.*?(-?\\d+)\\D*$");

	static Answers of(Runnable day) {
		var printed = new ByteArrayOutputStream();
		var stdout = System.out;
		System.setOut(new PrintStream(printed, true, UTF_8));
		try {
			day.run();
		} finally {
			System.setOut(stdout);
		}

		String part1 = null;
		String part2 = null;
		for (String line : printed.toString(UTF_8).lines().toList()) {
			var matcher = ANSWER_LINE.matcher(line);
			if (matcher.find()) {
				if (matcher.group(1).equals("1")) {
					part1 = matcher.group(2);
				} else {
					part2 = matcher.group(2);
				}
			}
		}
		return new Answers(part1, part2);
	}
}
