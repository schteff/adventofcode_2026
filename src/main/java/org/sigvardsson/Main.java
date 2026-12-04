package org.sigvardsson;

import static java.nio.charset.StandardCharsets.UTF_8;

import java.io.IOException;

public class Main {
	static void main() throws IOException {
		new Day1(fileToString("day1.txt"));
		new Day2(fileToString("day2.txt"));
		new Day3(fileToString("day3.txt"));
	}

	private static String fileToString(String file) throws IOException {
		return new String(Main.class.getClassLoader().getResourceAsStream(file).readAllBytes(), UTF_8);
	}
}
