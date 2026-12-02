
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (123456789L).
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            // Spawns exactly two tiles via the deterministic spawn algorithm.
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isFullBoard()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (canMergeWithNeighbor(r, c)) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean isFullBoard() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMergeWithNeighbor(int row, int col) {
            if (col < 3 && board[row][col] == board[row][col + 1]) {
                return true;
            }
            if (row < 3 && board[row][col] == board[row + 1][col]) {
                return true;
            }
            return false;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean moved = false;
            switch (dir) {
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                ArrayList<Integer> nonZeroValues = new ArrayList<>();
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                ArrayList<Integer> mergedValues = mergeValues(nonZeroValues);
                if (!mergedValues.equals(nonZeroValues)) {
                    moved = true;
                }
                for (int row = 0; row < 4; row++) {
                    board[row][col] = row < mergedValues.size() ? mergedValues.get(row) : 0;
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                ArrayList<Integer> nonZeroValues = new ArrayList<>();
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                ArrayList<Integer> mergedValues = mergeValues(nonZeroValues);
                if (!mergedValues.equals(nonZeroValues)) {
                    moved = true;
                }
                Collections.reverse(mergedValues);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = row < mergedValues.size() ? mergedValues.get(row) : 0;
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                ArrayList<Integer> nonZeroValues = new ArrayList<>(Arrays.asList(board[row]));
                nonZeroValues.removeAll(Collections.singleton(0));
                ArrayList<Integer> mergedValues = mergeValues(nonZeroValues);
                if (!mergedValues.equals(nonZeroValues)) {
                    moved = true;
                }
                mergedValues.addAll(Collections.nCopies(4 - mergedValues.size(), 0));
                board[row] = mergedValues.stream().mapToInt(i -> i).toArray();
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                ArrayList<Integer> nonZeroValues = new ArrayList<>(Arrays.asList(board[row]));
                Collections.reverse(nonZeroValues);
                nonZeroValues.removeAll(Collections.singleton(0));
                ArrayList<Integer> mergedValues = mergeValues(nonZeroValues);
                if (!mergedValues.equals(nonZeroValues)) {
                    moved = true;
                }
                Collections.reverse(mergedValues);
                mergedValues.addAll(Collections.nCopies(4 - mergedValues.size(), 0));
                board[row] = mergedValues.stream().mapToInt(i -> i).toArray();
            }
            return moved;
        }

        private ArrayList<Integer> mergeValues(ArrayList<Integer> values) {
            ArrayList<Integer> merged = new ArrayList<>();
            for (int i = 0; i < values.size(); ) {
                if (i + 1 < values.size() && values.get(i).equals(values.get(i + 1))) {
                    int newValue = values.get(i) * 2;
                    merged.add(newValue);
                    score += newValue;
                    i += 2;
                } else {
                    merged.add(values.get(i));
                    i++;
                }
            }
            return merged;
        }

        private void spawnTile() {
            // Determines the value to be spawned (2 with 90% probability, 4 with 10%)
            int value = rng.nextInt(10) == 0 ? 4 : 2;

            // Finds all empty positions on the board
            List<int[]> emptyPositions = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions.add(new int[]{r, c});
                    }
                }
            }
            if (!emptyPositions.isEmpty()) {
                // Chooses a random empty position and places the new value there
                int idx = rng.nextInt(emptyPositions.size());
                int[] pos = emptyPositions.get(idx);
                board[pos[0]][pos[1]] = value;
            }
        }

        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}