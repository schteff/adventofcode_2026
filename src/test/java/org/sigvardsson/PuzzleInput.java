package org.sigvardsson;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;

/**
 * Reads {@code dayN.txt} from {@code src/main/resources}. The inputs are not in git, so a test that needs one is
 * skipped instead of failing when the file is missing.
 */
final class PuzzleInput {

	private PuzzleInput() {
	}

	static String read(int day) {
		var file = "day" + day + ".txt";
		try (InputStream stream = PuzzleInput.class.getClassLoader().getResourceAsStream(file)) {
			assumeTrue(stream != null, () -> "Save your puzzle input as src/main/resources/" + file);
			return new String(stream.readAllBytes(), UTF_8);
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}
}
