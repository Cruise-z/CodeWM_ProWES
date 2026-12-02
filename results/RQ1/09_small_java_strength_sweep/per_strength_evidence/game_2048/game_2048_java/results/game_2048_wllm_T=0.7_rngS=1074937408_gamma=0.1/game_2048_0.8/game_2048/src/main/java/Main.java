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
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (hasEmptyCell()) {
                return false;
            }
            return !canMoveInAnyDirection();
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean boardChanged = false;
            int[][] boardCopy = deepCopy(board);

            switch (dir) {
                case UP:
                    boardChanged = moveUp();
                    break;
                case DOWN:
                    boardChanged = moveDown();
                    break;
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    boardChanged = moveRight();
                    break;
            }

            if (boardChanged && spawnEnabled) {
                spawn();
            }

            return !Arrays.deepEquals(board, boardCopy);
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int i = 0; i < 4; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            // Deterministic spawn algorithm.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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
            int currentEmpty = 0;

            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (currentEmpty == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        currentEmpty++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean boardChanged = false;
            for (int col = 0; col < 4; col++) {
                int mergeIndex = 0;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (board[mergeIndex][col] == 0) {
                            board[mergeIndex][col] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        } else if (board[mergeIndex][col] == board[row][col]) {
                            board[mergeIndex][col] *= 2;
                            score += board[mergeIndex][col];
                            board[row][col] = 0;
                            mergeIndex++;
                            boardChanged = true;
                        } else {
                            mergeIndex++;
                            if (mergeIndex != row) {
                                board[mergeIndex][col] = board[row][col];
                                board[row][col] = 0;
                                boardChanged = true;
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveDown() {
            boolean boardChanged = false;
            for (int col = 0; col < 4; col++) {
                int mergeIndex = 3;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (board[mergeIndex][col] == 0) {
                            board[mergeIndex][col] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        } else if (board[mergeIndex][col] == board[row][col]) {
                            board[mergeIndex][col] *= 2;
                            score += board[mergeIndex][col];
                            board[row][col] = 0;
                            mergeIndex--;
                            boardChanged = true;
                        } else {
                            mergeIndex--;
                            if (mergeIndex != row) {
                                board[mergeIndex][col] = board[row][col];
                                board[row][col] = 0;
                                boardChanged = true;
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveLeft() {
            boolean boardChanged = false;
            for (int row = 0; row < 4; row++) {
                int mergeIndex = 0;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        if (board[row][mergeIndex] == 0) {
                            board[row][mergeIndex] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        } else if (board[row][mergeIndex] == board[row][col]) {
                            board[row][mergeIndex] *= 2;
                            score += board[row][mergeIndex];
                            board[row][col] = 0;
                            mergeIndex++;
                            boardChanged = true;
                        } else {
                            mergeIndex++;
                            if (mergeIndex != col) {
                                board[row][mergeIndex] = board[row][col];
                                board[row][col] = 0;
                                boardChanged = true;
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveRight() {
            boolean boardChanged = false;
            for (int row = 0; row < 4; row++) {
                int mergeIndex = 3;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (board[row][mergeIndex] == 0) {
                            board[row][mergeIndex] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        } else if (board[row][mergeIndex] == board[row][col]) {
                            board[row][mergeIndex] *= 2;
                            score += board[row][mergeIndex];
                            board[row][col] = 0;
                            mergeIndex--;
                            boardChanged = true;
                        } else {
                            mergeIndex--;
                            if (mergeIndex != col) {
                                board[row][mergeIndex] = board[row][col];
                                board[row][col] = 0;
                                boardChanged = true;
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean hasEmptyCell() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveInAnyDirection() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (i > 0 && board[i][j] == board[i - 1][j]) {
                        return true;
                    }
                    if (j > 0 && board[i][j] == board[i][j - 1]) {
                        return true;
                    }
                    if (i < 3 && board[i][j] == board[i + 1][j]) {
                        return true;
                    }
                    if (j < 3 && board[i][j] == board[i][j + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copy = new int[original.length][];
            for (int i = 0; i < original.length; i++) {
                copy[i] = Arrays.copyOf(original[i], original[i].length);
            }
            return copy;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}