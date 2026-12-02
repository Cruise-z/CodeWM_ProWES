
import java.util.Arrays;
import java.util.Random;

class Main {

    // Headless entrypoint
    public static void main(String[] args) {
        new Game();
    }

    // Game state owner and rules: board, RNG, score, flags; moves; spawn; win/loss; reset
    public static class Game {
        private static final int GRID_SIZE = 4;
        private static final long SEED = 123456789L;
        private static final double SPAWN_FOUR_PROBABILITY = 0.1;

        private int[][] board = new int[GRID_SIZE][GRID_SIZE];
        private Random rng = new Random(SEED);
        private int score = 0;
        private boolean spawnEnabled;

        public Game() {
            spawnEnabled = true;
            spawn();
            spawn();
        }

        // Returns a defensive deep copy of the 4x4 board
        public int[][] getBoard() {
            int[][] boardCopy = new int[GRID_SIZE][GRID_SIZE];
            for (int i = 0; i < GRID_SIZE; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], GRID_SIZE);
            }
            return boardCopy;
        }

        // Returns the cumulative score (sum of merged tile values across all moves)
        public int getScore() {
            return score;
        }

        // Returns true if any tile is at least 2048 (win condition)
        public boolean isWon() {
            for (int i = 0; i < GRID_SIZE; i++) {
                for (int j = 0; j < GRID_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically
        public boolean isLost() {
            if (canMove()) {
                return false;
            }
            for (int i = 0; i < GRID_SIZE; i++) {
                for (int j = 0; j < GRID_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                    if (i < GRID_SIZE - 1 && board[i][j] == board[i + 1][j]) {
                        return false;
                    }
                    if (j < GRID_SIZE - 1 && board[i][j] == board[i][j + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        // Applies a move in the given direction
        public boolean move(Direction dir) {
            boolean boardChanged = performMove(dir);
            if (boardChanged && spawnEnabled) {
                spawn();
            }
            return boardChanged;
        }

        // Resets to initial deterministic state
        public void reset() {
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < GRID_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            spawn();
            spawn();
        }

        // Replaces all 16 cells of the board from the provided 4x4 array
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
            for (int i = 0; i < GRID_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], GRID_SIZE);
            }
        }

        // Helper function to spawn tiles
        private void spawn() {
            if (!canSpawn()) return;

            // Collect all empty cells
            ArrayList<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < GRID_SIZE; i++) {
                for (int j = 0; j < GRID_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }

            // Pick a random cell
            int spawnIdx = rng.nextInt(emptyCells.size());
            int spawnRow = emptyCells.get(spawnIdx)[0];
            int spawnCol = emptyCells.get(spawnIdx)[1];

            // Place 4 or 2 randomly
            board[spawnRow][spawnCol] = rng.nextBoolean(SPAWN_FOUR_PROBABILITY) ? 4 : 2;
        }

        // Helper function to check if we can spawn tiles
        private boolean canSpawn() {
            for (int i = 0; i < GRID_SIZE; i++) {
                for (int j = 0; j < GRID_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        // Helper function to perform the move
        private boolean performMove(Direction dir) {
            boolean changed = false;
            if (dir == Direction.LEFT || dir == Direction.RIGHT) {
                for (int i = 0; i < GRID_SIZE; i++) {
                    changed |= compressRow(dir, board[i]);
                }
            } else {
                for (int i = 0; i < GRID_SIZE; i++) {
                    int[] column = new int[GRID_SIZE];
                    for (int j = 0; j < GRID_SIZE; j++) {
                        column[j] = board[j][i];
                    }
                    changed |= compressRow(dir, column);
                    for (int j = 0; j < GRID_SIZE; j++) {
                        board[j][i] = column[j];
                    }
                }
            }
            return changed;
        }

        // Helper function to compress a line of cells
        private boolean compressRow(Direction dir, int[] row) {
            if (isEmpty(row)) {
                return false;
            }

            ArrayList<Integer> list = new ArrayList<>();
            for (int value : row) {
                if (value > 0) {
                    list.add(value);
                }
            }

            if (list.size() > 1) {
                for (int i = 0; i < list.size() - 1; i++) {
                    if (list.get(i).equals(list.get(i + 1))) {
                        // merge
                        list.set(i, list.get(i) * 2);
                        // increment score
                        score += list.get(i);
                        // remove next element
                        list.remove(i + 1);
                    }
                }
            }

            if (list.size() != row.length) {
                list.addAll(Collections.nCopies(GRID_SIZE - list.size(), 0));
            }

            if (dir == Direction.RIGHT) Collections.reverse(list);

            for (int i = 0; i < list.size(); i++) {
                row[i] = list.get(i);
            }

            // Check if the row got any different
            for (int i = 0; i < row.length; i++) {
                if (row[i] != board[row.length][i]) {
                    return true;
                }
            }

            // Return whether we changed anything
            return !list.equals(Arrays.stream(board[row.length]).boxed().collect(Collectors.toList()));
        }


        // Helper function to check if row or col has any elements
        private boolean isEmpty(int[] row) {
            for (int value : row) {
                if (value > 0) {
                    return true;
                }
            }
            return false;
        }


        // Helper function to check if there are any moves left
        private boolean canMove() {
            for (Direction direction : Direction.values()) {
                for (int i = 0; i < GRID_SIZE; i++) {
                    int[] row = new int[GRID_SIZE];
                    System.arraycopy(board[i], 0, row, 0, GRID_SIZE);
                    compressRow(direction, row);
                    if (!Arrays.equals(board[i], row)) {
                        return true;
                    }
                }
                for (int i = 0; i < GRID_SIZE; i++) {
                    int[] column = new int[GRID_SIZE];
                    for (int j = 0; j < GRID_SIZE; j++) {
                        column[j] = board[j][i];
                    }
                    compressRow(direction, column);
                    for (int j = 0; j < GRID_SIZE; j++) {
                        column[j] = board[j][i];
                    }
                    if (!Arrays.equals(column, board[j])) {
                        return true;
                    }
                }
            }
            return false;
        }


        // Directions Enum
        public static enum Direction {
            UP,
            DOWN,
            LEFT,
            RIGHT
        }
    }
}