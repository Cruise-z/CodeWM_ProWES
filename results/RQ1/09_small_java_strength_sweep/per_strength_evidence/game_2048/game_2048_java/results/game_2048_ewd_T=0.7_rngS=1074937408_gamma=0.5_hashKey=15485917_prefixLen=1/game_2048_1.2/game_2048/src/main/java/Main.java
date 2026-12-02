import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately without reading input or exiting the JVM.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (123456789L).
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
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
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (i < 3 && board[i][j] == board[i + 1][j]) {
                        return false;
                    }
                    if (j < 3 && board[i][j] == board[i][j + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move. Returns true if the board changed.
            // After a change and if spawnEnabled is true, spawns exactly one new tile deterministically.
            boolean boardChanged = false;
            int[][] newBoard = new int[4][4];

            switch (dir) {
                case UP:
                    boardChanged = moveUp(newBoard);
                    break;
                case DOWN:
                    boardChanged = moveDown(newBoard);
                    break;
                case LEFT:
                    boardChanged = moveLeft(newBoard);
                    break;
                case RIGHT:
                    boardChanged = moveRight(newBoard);
                    break;
            }

            if (boardChanged) {
                this.board = newBoard;
                if (spawnEnabled) {
                    spawn();
                }
            }

            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            this.board = new int[4][4];
            this.rng.setSeed(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            // Deterministic spawn algorithm
            int emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }

            if (emptyCount == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            emptyCount = 0;

            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (emptyCount == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        emptyCount++;
                    }
                }
            }
        }

        private boolean moveUp(int[][] newBoard) {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                int newRow = 0;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (newRow > 0 && newBoard[newRow - 1][col] == board[row][col] && lastMergedRow != newRow - 1) {
                            newBoard[newRow - 1][col] *= 2;
                            score += newBoard[newRow - 1][col];
                            lastMergedRow = newRow - 1;
                            changed = true;
                        } else {
                            if (newBoard[newRow][col] != board[row][col]) {
                                changed = true;
                            }
                            newBoard[newRow][col] = board[row][col];
                            newRow++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown(int[][] newBoard) {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                int newRow = 3;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (newRow < 3 && newBoard[newRow + 1][col] == board[row][col] && lastMergedRow != newRow + 1) {
                            newBoard[newRow + 1][col] *= 2;
                            score += newBoard[newRow + 1][col];
                            lastMergedRow = newRow + 1;
                            changed = true;
                        } else {
                            if (newBoard[newRow][col] != board[row][col]) {
                                changed = true;
                            }
                            newBoard[newRow][col] = board[row][col];
                            newRow--;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft(int[][] newBoard) {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                int newCol = 0;
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        if (newCol > 0 && newBoard[row][newCol - 1] == board[row][col] && lastMergedCol != newCol - 1) {
                            newBoard[row][newCol - 1] *= 2;
                            score += newBoard[row][newCol - 1];
                            lastMergedCol = newCol - 1;
                            changed = true;
                        } else {
                            if (newBoard[row][newCol] != board[row][col]) {
                                changed = true;
                            }
                            newBoard[row][newCol] = board[row][col];
                            newCol++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight(int[][] newBoard) {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                int newCol = 3;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (newCol < 3 && newBoard[row][newCol + 1] == board[row][col] && lastMergedCol != newCol + 1) {
                            newBoard[row][newCol + 1] *= 2;
                            score += newBoard[row][newCol + 1];
                            lastMergedCol = newCol + 1;
                            changed = true;
                        } else {
                            if (newBoard[row][newCol] != board[row][col]) {
                                changed = true;
                            }
                            newBoard[row][newCol] = board[row][col];
                            newCol--;
                        }
                    }
                }
            }
            return changed;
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
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}