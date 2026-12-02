import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible.
            if (canMove()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean moved = false;
            int[][] originalBoard = getBoard();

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
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }

            if (moved && spawnEnabled) {
                spawnTile();
            }

            return !Arrays.deepEquals(originalBoard, getBoard());
        }

        public void reset() {
            // Resets to initial deterministic state.
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns exactly one new tile deterministically.
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCells = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int index = rng.nextInt(emptyCells);
            int cellCounter = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (cellCounter == index) {
                            board[i][j] = value;
                            return;
                        }
                        cellCounter++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRow = 0;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            score += board[lastRow][col];
                            board[row][col] = 0;
                            lastRow++;
                            moved = true;
                        } else {
                            if (lastRow != row - 1) {
                                board[lastRow + 1][col] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                            }
                            lastRow++;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRow = BOARD_SIZE - 1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            score += board[lastRow][col];
                            board[row][col] = 0;
                            lastRow--;
                            moved = true;
                        } else {
                            if (lastRow != row + 1) {
                                board[lastRow - 1][col] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                            }
                            lastRow--;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastCol = 0;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            score += board[row][lastCol];
                            board[row][col] = 0;
                            lastCol++;
                            moved = true;
                        } else {
                            if (lastCol != col - 1) {
                                board[row][lastCol + 1] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                            }
                            lastCol++;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastCol = BOARD_SIZE - 1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            score += board[row][lastCol];
                            board[row][col] = 0;
                            lastCol--;
                            moved = true;
                        } else {
                            if (lastCol != col + 1) {
                                board[row][lastCol - 1] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                            }
                            lastCol--;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean canMove() {
            // Checks if any move is possible.
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                    if (i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j]) {
                        return true;
                    }
                    if (j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}