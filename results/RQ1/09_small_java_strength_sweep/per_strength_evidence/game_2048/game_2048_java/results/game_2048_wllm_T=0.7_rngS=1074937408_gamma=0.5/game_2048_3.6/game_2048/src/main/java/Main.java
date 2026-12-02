
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Game and returns immediately without reading input or exiting the JVM.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (123456789L).
        // Spawns exactly two tiles via the deterministic spawn algorithm.
        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        // Returns a defensive deep copy of the 4x4 board.
        // Zero denotes empty cells.
        public int[][] getBoard() {
            return deepCopy(board);
        }

        // Returns the cumulative score (sum of merged tile values across all moves).
        public int getScore() {
            return score;
        }

        // Returns true if any tile is at least 2048 (win condition).
        public boolean isWon() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
        public boolean isLost() {
            if (hasEmptyCells()) {
                return false;
            }
            return !canMoveInDirection(Direction.UP) && !canMoveInDirection(Direction.DOWN) &&
                   !canMoveInDirection(Direction.LEFT) && !canMoveInDirection(Direction.RIGHT);
        }

        // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move,
        // and score increases by sum of merged values in this move. Returns true if the board changed. After a change
        // and if spawnEnabled is true, spawns exactly one new tile deterministically. A no-op move does not spawn.
        public boolean move(Direction dir) {
            int[][] boardBefore = deepCopy(board);
            switch (dir) {
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
            }
            if (!Arrays.deepEquals(boardBefore, board)) {
                if (spawnEnabled) {
                    spawn();
                }
                return true;
            }
            return false;
        }

        // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG,
        // and spawns exactly two tiles deterministically.
        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
        // Sets score to 0 and sets spawnEnabled according to the parameter.
        // Does not spawn a tile upon setting. Defensive copy taken from input.
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            this.board = deepCopy(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private int[][] deepCopy(int[][] original) {
            if (original == null) {
                return null;
            }
            int[][] copy = new int[original.length][original[0].length];
            for (int r = 0; r < original.length; r++) {
                System.arraycopy(original[r], 0, copy[r], 0, original[0].length);
            }
            return copy;
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveInDirection(Direction dir) {
            switch (dir) {
                case UP:
                    return canMoveInDirectionHelper(r1 -> board[r1], r1 -> board[r1 + 1], 0);
                case DOWN:
                    return canMoveInDirectionHelper(r1 -> board[r1 + 1], r1 -> board[r1], 0);
                case LEFT:
                    return canMoveInDirectionHelper(c1 -> board[r1][c1], c1 -> board[r1][c1 + 1], 0);
                case RIGHT:
                    return canMoveInDirectionHelper(c1 -> board[r1][c1 + 1], c1 -> board[r1][c1], 0);
                default:
                    return false;
            }
        }

        private boolean canMoveInDirectionHelper(IndexMapper f1, IndexMapper f2, int index) {
            for (int r1 = index; r1 < 4; r1++) {
                for (int r2 = index; r2 < 4; r2++) {
                    int currCell = f1.apply(r1, r2);
                    int nextCell = f2.apply(r1, r2);
                    if (currCell != 0 && (nextCell == 0 || currCell == nextCell)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private interface IndexMapper {
            int apply(int... indexes);
        }

        private void moveUp() {
            for (int col = 0; col < 4; col++) {
                ArrayList<Integer> column = new ArrayList<>(List.of(board[0][col], board[1][col], board[2][col], board[3][col]));
                mergeAndSlide(column);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = column.get(row);
                }
            }
        }

        private void moveDown() {
            for (int col = 0; col < 4; col++) {
                ArrayList<Integer> column = new ArrayList<>(List.of(board[0][col], board[1][col], board[2][col], board[3][col]));
                Collections.reverse(column);
                mergeAndSlide(column);
                Collections.reverse(column);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = column.get(row);
                }
            }
        }

        private void moveLeft() {
            for (int row = 0; row < 4; row++) {
                ArrayList<Integer> column = new ArrayList<>(List.of(board[row]));
                mergeAndSlide(column);
                System.arraycopy(column.toArray(new Integer[0]), 0, board[row], 0, 4);
            }
        }

        private void moveRight() {
            for (int row = 0; row < 4; row++) {
                ArrayList<Integer> column = new ArrayList<>(List.of(board[row]));
                Collections.reverse(column);
                mergeAndSlide(column);
                Collections.reverse(column);
                System.arraycopy(column.toArray(new Integer[0]), 0, board[row], 0, 4);
            }
        }

        private void mergeAndSlide(ArrayList<Integer> list) {
            removeZeros(list);
            for (int i = 0; i < list.size() - 1; i++) {
                if (list.get(i) == list.get(i + 1)) {
                    int sum = list.get(i) + list.get(i + 1);
                    list.set(i, sum);
                    list.remove(i + 1);
                    score += sum;
                }
            }
            removeZeros(list);
        }

        private void removeZeros(List<Integer> list) {
            for (int i = 0; i < 4; i++) {
                if (i >= list.size() || list.get(i) == 0) {
                    list.add(0);
                }
            }
            for (int i = 0; i < 4; i++) {
                if (list.get(0) == 0) {
                    list.remove(0);
                }
            }
        }

        private void spawn() {
            List<Integer> emptyPositions = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions.add(r * 4 + c);
                    }
                }
            }
            if (emptyPositions.isEmpty()) {
                return;
            }
            int index = emptyPositions.get(rng.nextInt(emptyPositions.size()));
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            board[index / 4][index % 4] = value;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;
    }
}