package org.sigvardsson;

import static java.util.Comparator.comparingInt;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class Day3 {
	public Day3(String input) {
		var forest = input.lines().toList();
		int columns = forest.get(0).length();
		int rows = forest.size();

		int squares = 0;
		//		boolean[][] grid = new boolean[rows][columns];
		for (int r = 0; r < forest.size(); r++) {
			String row = forest.get(r);
			for (int c = 0; c < row.length(); c++) {
				//				grid[r][c] = isTree(row, c);

				if (isTree(row, c)) {
					for (int rc = c + 1; rc < row.length(); rc++) {
						if (isTree(row, rc)) {
							int sideLength = rc - c;
							int row2Index = r + sideLength;
							if (row2Index < forest.size()) {
								String row2 = forest.get(row2Index);
								if (isTree(row2, c) && isTree(row2, rc)) {
									squares++;
								}
							}
						}
					}
				}
			}
		}

		System.out.println("Dag 3 - Del 1: " + squares + " squares");

		//		for(int i = 0; i < grid.length; i++) {
		//			for (int j = 0; j < grid[i].length; j++) {
		//				System.out.print(grid[i][j] ? "🌲" : "🐾");
		//			}
		//			System.out.println();
		//		}

		List<Square> foundSquares = new ArrayList<>();
		int part2Squares = 0;
		for (int ar = 0; ar < forest.size(); ar++) {
			String aRow = forest.get(ar);
			for (int ac = 0; ac < aRow.length(); ac++) {
				if (isTree(aRow, ac)) {
					for (int br = ar; br < forest.size(); br++) {
						String bRow = forest.get(br);
						for (int bc = 0; bc < aRow.length(); bc++) {
							if (!(ar == br && ac == bc) && isTree(bRow, bc)) {
								// Hörn B är hittat på br, bc

								//										. A . . . . . .
								//										. . . . B . . .
								//										. . . . . . . .
								//										C . . . . . . .
								//										. . . D . . . .

								//										. . . A . . . .
								//										B . . . . . . .
								//										. . . . . . . .
								//										. . . . C . . .
								//										. D . . . . . .

								int colsDiff = bc - ac;
								int rowsDiff = br - ar;

								// Hörn C bör vara på:
								int cr = ar + colsDiff;
								int cc = ac - rowsDiff;
								boolean cIsTree = withinForest(cr, forest, cc) && isTree(forest.get(cr), cc);

								// Hörn D bör vara på:
								int dr = cr + rowsDiff;
								int dc = cc + colsDiff;
								boolean dIsTree = withinForest(dr, forest, dc) && isTree(forest.get(dr), dc);

								if (cIsTree && dIsTree) {
									Square square = createSquare(ar, ac, br, bc, cr, cc, dr, dc);
									if (!foundSquares.contains(square)) {
										foundSquares.add(square);
										part2Squares++;
									}
								}
							}
						}
					}
				}
			}
		}

		System.out.println("Dag 3 - Del 2: " + part2Squares + " skewed squares");
	}

	private static Square createSquare(int ar, int ac, int br, int bc, int cr, int cc, int dr, int dc) {
		return new Square(new Coordinate(ar, ac), new Coordinate(br, bc), new Coordinate(cr, cc), new Coordinate(dr, dc));
	}

	private static boolean isTree(String row2, int rc) {
		return row2.charAt(rc) == '#';
	}

	private static boolean withinForest(int row, List<String> forest, int col) {
		return row >= 0 && row < forest.size() && col >= 0 && col < forest.get(row).length();
	}

	private record Coordinate(int row, int col) {
	}

	private static class Square {
		private final TreeSet<Coordinate> coordinates = new TreeSet<>(
				comparingInt(Coordinate::row).thenComparingInt(Coordinate::col));

		public Square(Coordinate a, Coordinate b, Coordinate c, Coordinate d) {

			coordinates.add(a);
			coordinates.add(b);
			coordinates.add(c);
			coordinates.add(d);
		}

		@Override
		public boolean equals(Object other) {
			if (this == other)
				return true;
			if (other == null || getClass() != other.getClass())
				return false;
			return coordinates.equals(((Square) other).coordinates);
		}
	}
}
