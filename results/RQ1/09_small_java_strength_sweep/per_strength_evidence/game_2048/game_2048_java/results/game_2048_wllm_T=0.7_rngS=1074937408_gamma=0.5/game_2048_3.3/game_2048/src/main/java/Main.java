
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

        // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (123456789L).
        // Spawns exactly two tiles via the deterministic spawn algorithm.
        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawnTile();
            }
        }

        // Returns a defensive deep copy of the 4x4 board.
        // Zero denotes empty cells.
        public int[][] getBoard() {
            return deepCopyBoard(board);
        }

        // Returns the cumulative score (sum of merged tile values across all moves).
        public int getScore() {
            return score;
        }

        // Returns true if any tile is at least 2048 (win condition).
        public boolean isWon() {
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        // Returns true when no moves are possible:
        // no zero cells and no adjacent equal tiles horizontally or vertically.
        public boolean isLost() {
            if (!isFull()) {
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

        // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move.
        // Returns true if the board changed. After a change and if spawnEnabled is true, spawns exactly one new tile deterministically. A no-op move does not spawn.
        public boolean move(Direction dir) {
            int[][] tempBoard = deepCopyBoard(board);
            switch (dir) {
                case LEFT:
                    for (int r = 0; r < 4; r++) {
                        moveRowLeft(r);
                    }
                    break;
                case RIGHT:
                    for (int r = 0; r < 4; r++) {
                        reverseArray(board[r]);
                        moveRowLeft(r);
                        reverseArray(board[r]);
                    }
                    break;
                case UP:
                    for (int c = 0; c < 4; c++) {
                        rotateColumnUp(c);
                    }
                    break;
                case DOWN:
                    for (int c = 0; c < 4; c++) {
                        rotateColumnDown(c);
                    }
                    break;
            }
            if (!Arrays.deepEquals(board, tempBoard)) {
                if (spawnEnabled) {
                    spawnTile();
                }
                return true;
            }
            return false;
        }

        // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawnTile();
            }
        }

        // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
        // Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting.
        // Defensive copy taken from input.
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4 || board[1].length != 4 || board[2].length != 4 || board[3].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4.");
            }
            this.board = deepCopyBoard(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private int[][] deepCopyBoard(int[][] board) {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copy[r], 0, 4);
            }
            return copy;
        }

        private boolean isFull() {
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private void spawnTile() {
            List<Integer> emptyCells = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(r * 4 + c);
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                Collections.shuffle(emptyCells, rng);
                int index = emptyCells.get(0);
                int row = index / 4;
                int col = index % 4;
                board[row][col] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }

        private void moveRowLeft(int row) {
            for (int targetCol = 0; targetCol < 4; targetCol++) {
                if (board[row][targetCol] != 0) continue;
                for (int srcCol = targetCol + 1; srcCol < 4; srcCol++) {
                    if (board[row][srcCol] != 0) {
                        board[row][targetCol] = board[row][srcCol];
                        board[row][srcCol] = 0;
                        break;
                    }
                }
            }
            for (int targetCol = 0; targetCol < 4; targetCol++) {
                if (board[row][targetCol] != 0) continue;
                if (targetCol < 2 && board[row][targetCol + 1] == board[row][targetCol + 2]) {
                    board[row][targetCol] = board[row][targetCol + 1] * 2;
                    board[row][targetCol + 1] = board[row][targetCol + 2];
                    board[row][targetCol + 2] = 0;
                    score += board[row][targetCol];
                } else if (board[row][targetCol + 1] != 0) {
                    board[row][targetCol] = board[row][targetCol + 1];
                    board[row][targetCol + 1] = 0;
                }
            }
        }

        private void rotateColumnUp(int col) {
            reverseArray(columnToArray(col));
            moveRowLeft(col);
            reverseArray(columnToArray(col));
            for (int r = 0; r < 4; r++) {
                board[r][col] = board[col][r];
            }
        }

        private void rotateColumnDown(int col) {
            columnToArray(col);
            moveRowLeft(col);
            for (int r = 0; r < 4; r++) {
                board[r][col] = board[col][3 - r];
            }
        }

        private int[] columnToArray(int col) {
            int[] array = new int[4];
            for (int r = 0; r < 4; r++) {
                array[r] = board[r][col];
            }
            return array;
        }

        private void reverseArray(int[] array) {
            for (int left = 0, right = array.length - 1; left < right; left++, right--) {
                int temp = array[left];
                array[left] = array[right];
                array[right] = temp;
            }
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}