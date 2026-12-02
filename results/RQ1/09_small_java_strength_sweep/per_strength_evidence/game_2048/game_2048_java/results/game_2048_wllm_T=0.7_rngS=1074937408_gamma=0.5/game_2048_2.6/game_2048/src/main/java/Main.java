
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
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board. Zero denotes empty cells.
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
            if (!isBoardFull()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (r < 3 && board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                    if (c < 3 && board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move. Returns true if the board changed. After a change and if spawnEnabled is true, spawns exactly one new tile deterministically. A no-op move does not spawn.
            boolean changed = false;
            switch (dir) {
                case UP:
                    changed = moveUp();
                    break;
                case DOWN:
                    changed = moveDown();
                    break;
                case LEFT:
                    changed = moveLeft();
                    break;
                case RIGHT:
                    changed = moveRight();
                    break;
            }
            if (changed && spawnEnabled) {
                spawn();
            }
            return changed;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> column = new ArrayList<>();
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        column.add(board[r][c]);
                    }
                }
                changed |= mergeAndCompress(column);
                for (int r = 0; r < 4; r++) {
                    board[r][c] = (r < column.size()) ? column.get(r) : 0;
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> column = new ArrayList<>();
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        column.add(board[r][c]);
                    }
                }
                changed |= mergeAndCompress(column);
                Collections.reverse(column);
                for (int r = 0; r < 4; r++) {
                    board[r][c] = (r < column.size()) ? column.get(r) : 0;
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> row = new ArrayList<>(Arrays.asList(Arrays.copyOf(board[r], 4)));
                removeZeros(row);
                changed |= mergeAndCompress(row);
                removeZeros(row);
                board[r] = row.stream().mapToInt(i -> i).toArray();
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> row = new ArrayList<>(Arrays.asList(Arrays.copyOf(board[r], 4)));
                Collections.reverse(row);
                removeZeros(row);
                changed |= mergeAndCompress(row);
                Collections.reverse(row);
                removeZeros(row);
                board[r] = row.stream().mapToInt(i -> i).toArray();
            }
            return changed;
        }

        private boolean mergeAndCompress(List<Integer> list) {
            boolean changed = false;
            for (int i = 0; i < list.size() - 1; i++) {
                if (list.get(i).equals(list.get(i + 1))) {
                    list.set(i, list.get(i) + list.get(i + 1));
                    score += list.get(i);
                    list.remove(i + 1);
                    changed = true;
                }
            }
            return changed;
        }

        private void removeZeros(List<Integer> list) {
            list.removeAll(Collections.singletonList(0));
        }

        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean isBoardFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private void spawn() {
            if (isBoardFull()) {
                return;
            }
            List<int[]> emptyCells = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(new int[]{r, c});
                    }
                }
            }
            int[] position = emptyCells.get(rng.nextInt(emptyCells.size()));
            board[position[0]][position[1]] = (rng.nextInt(10) == 0) ? 4 : 2;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}