import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible.
            if (hasEmptyCell()) {
                return false;
            }
            return !canMoveInAnyDirection();
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            int[][] originalBoard = getBoard();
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
            return !Arrays.deepEquals(originalBoard, getBoard());
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawn exactly one new tile deterministically.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int index = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (index == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        index++;
                    }
                }
            }
        }

        private boolean hasEmptyCell() {
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveInAnyDirection() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (r > 0 && board[r][c] == board[r - 1][c]) return true;
                    if (r < 3 && board[r][c] == board[r + 1][c]) return true;
                    if (c > 0 && board[r][c] == board[r][c - 1]) return true;
                    if (c < 3 && board[r][c] == board[r][c + 1]) return true;
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0;
                        for (int newRow = 0; newRow <= r; newRow++) {
                            if (board[newRow][c] == 0) {
                                board[newRow][c] = currentValue;
                                moved = true;
                                break;
                            } else if (newRow != lastMergedRow && board[newRow][c] == currentValue) {
                                board[newRow][c] *= 2;
                                score += board[newRow][c];
                                lastMergedRow = newRow;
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
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0;
                        for (int newRow = 3; newRow >= r; newRow--) {
                            if (board[newRow][c] == 0) {
                                board[newRow][c] = currentValue;
                                moved = true;
                                break;
                            } else if (newRow != lastMergedRow && board[newRow][c] == currentValue) {
                                board[newRow][c] *= 2;
                                score += board[newRow][c];
                                lastMergedRow = newRow;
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
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0;
                        for (int newCol = 0; newCol <= c; newCol++) {
                            if (board[r][newCol] == 0) {
                                board[r][newCol] = currentValue;
                                moved = true;
                                break;
                            } else if (newCol != lastMergedCol && board[r][newCol] == currentValue) {
                                board[r][newCol] *= 2;
                                score += board[r][newCol];
                                lastMergedCol = newCol;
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
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0;
                        for (int newCol = 3; newCol >= c; newCol--) {
                            if (board[r][newCol] == 0) {
                                board[r][newCol] = currentValue;
                                moved = true;
                                break;
                            } else if (newCol != lastMergedCol && board[r][newCol] == currentValue) {
                                board[r][newCol] *= 2;
                                score += board[r][newCol];
                                lastMergedCol = newCol;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}