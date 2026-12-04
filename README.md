# Advent of Code 2026

My solutions to the [Advent of Code 2026](https://adventofcode.com/2026) puzzles, in Java.

I write the solutions without AI. The only thing AI does here is manage the git repository.

## Puzzle inputs

The inputs are not in the repo, because the Advent of Code author asks people not to share them. To run a day, save your own input as `src/main/resources/dayN.txt` and run `org.sigvardsson.Main`.

## Tests

Run `./gradlew test`. Each day has a test class in `src/test/java/org/sigvardsson` that checks the examples from the puzzle text and my answers for my own input. The tests read the answers from what the day prints. A test that needs `dayN.txt` is skipped when the file is missing.
