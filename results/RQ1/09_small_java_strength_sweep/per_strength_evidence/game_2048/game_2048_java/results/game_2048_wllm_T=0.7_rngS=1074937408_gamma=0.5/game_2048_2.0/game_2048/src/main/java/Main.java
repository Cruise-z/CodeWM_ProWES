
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
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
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
            if (!isBoardFull()) {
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
            // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move. Returns true if the board changed. After a change and if spawnEnabled is true, spawns exactly one new tile deterministically. A no-op move does not spawn.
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
                int lastMergedRow = -1;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        for (int targetRow = 0; targetRow < row; targetRow++) {
                            if (board[targetRow][col] == 0) {
                                board[targetRow][col] = board[row][col];
                                board[row][col] = 0;
                                row--;
                                moved = true;
                                break;
                            } else if (board[targetRow][col] == board[row][col] && targetRow != lastMergedRow) {
                                board[targetRow][col] += board[row][col];
                                board[row][col] = 0;
                                score += board[targetRow][col];
                                lastMergedRow = targetRow;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        for (int targetRow = 3; targetRow > row; targetRow--) {
                            if (board[targetRow][col] == 0) {
                                board[targetRow][col] = board[row][col];
                                board[row][col] = 0;
                                row++;
                                moved = true;
                                break;
                            } else if (board[targetRow][col] == board[row][col] && targetRow != lastMergedRow) {
                                board[targetRow][col] += board[row][col];
                                board[row][col] = 0;
                                score += board[targetRow][col];
                                lastMergedRow = targetRow;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        for (int targetCol = 0; targetCol < col; targetCol++) {
                            if (board[row][targetCol] == 0) {
                                board[row][targetCol] = board[row][col];
                                board[row][col] = 0;
                                col--;
                                moved = true;
                                break;
                            } else if (board[row][targetCol] == board[row][col] && targetCol != lastMergedCol) {
                                board[row][targetCol] += board[row][col];
                                board[row][col] = 0;
                                score += board[row][targetCol];
                                lastMergedCol = targetCol;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        for (int targetCol = 3; targetCol > col; targetCol--) {
                            if (board[row][targetCol] == 0) {
                                board[row][targetCol] = board[row][col];
                                board[row][col] = 0;
                                col++;
                                moved = true;
                                break;
                            } else if (board[row][targetCol] == board[row][col] && targetCol != lastMergedCol) {
                                board[row][targetCol] += board[row][col];
                                board[row][col] = 0;
                                score += board[row][targetCol];
                                lastMergedCol = targetCol;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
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
            if (board.length != 4 || board[0].length != 4 || board[1].length != 4 || board[2].length != 4 || board[3].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4.");
            }
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Determines where to spawn a new tile based on the current board state.
            int emptyCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int currentIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}