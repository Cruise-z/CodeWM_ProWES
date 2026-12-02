import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {

        private final int BOARD_SIZE = 4;
        private final long DEFAULT_SEED = 123456789L;
        private final Random rng = new Random(DEFAULT_SEED);
        private final int[][] board = new int[BOARD_SIZE][BOARD_SIZE];
        private int score;
        private boolean spawnEnabled;

        public Game() {
            reset();
        }

        public int[][] getBoard() {
            // Return a deep copy of the board
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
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
            if (!canMove()) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    for (int j = 0; j < BOARD_SIZE; j++) {
                        if (board[i][j] == 0) {
                            return false;
                        }
                    }
                }
                for (int i = 0; i < BOARD_SIZE; i++) {
                    for (int j = 0; j < BOARD_SIZE - 1; j++) {
                        if (board[i][j] == board[i][j + 1]) {
                            return false;
                        }
                    }
                }
                for (int j = 0; j < BOARD_SIZE; j++) {
                    for (int i = 0; i < BOARD_SIZE - 1; i++) {
                        if (board[i][j] == board[i + 1][j]) {
                            return false;
                        }
                    }
                }
                return true;
            }
            return false;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = performMove(dir);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int index = rng.nextInt(emptyCells.size());
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                int[] pos = emptyCells.get(index);
                board[pos[0]][pos[1]] = value;
            }
        }

        private boolean canMove() {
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

        private boolean performMove(Direction dir) {
            boolean boardChanged = false;
            switch (dir) {
                case UP:
                    boardChanged |= moveUp();
                    break;
                case DOWN:
                    boardChanged |= moveDown();
                    break;
                case LEFT:
                    boardChanged |= moveLeft();
                    break;
                case RIGHT:
                    boardChanged |= moveRight();
                    break;
            }
            return boardChanged;
        }

        private boolean moveUp() {
            boolean boardChanged = false;
            for (int j = 0; j < BOARD_SIZE; j++) {
                int lastNonZeroRow = 0;
                int mergeValue = 0;
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (board[i][j] != 0) {
                        if (mergeValue > 0 && board[i][j] == mergeValue) {
                            board[lastNonZeroRow - 1][j] *= 2;
                            board[i][j] = 0;
                            score += mergeValue * 2;
                            lastNonZeroRow--;
                            mergeValue = 0;
                            boardChanged = true;
                        } else {
                            boardChanged |= board[i] != board[lastNonZeroRow];
                            board[lastNonZeroRow--][j] = board[i][j];
                            board[i][j] = 0;
                            mergeValue = board[i][j];
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveDown() {
            boolean boardChanged = false;
            for (int j = 0; j < BOARD_SIZE; j++) {
                int lastNonZeroRow = BOARD_SIZE - 1;
                int mergeValue = 0;
                for (int i = BOARD_SIZE - 1; i >= 0; i--) {
                    if (board[i][j] != 0) {
                        if (mergeValue > 0 && board[i][j] == mergeValue) {
                            board[lastNonZeroRow + 1][j] *= 2;
                            board[i][j] = 0;
                            score += mergeValue * 2;
                            lastNonZeroRow++;
                            mergeValue = 0;
                            boardChanged = true;
                        } else {
                            boardChanged |= board[i] != board[lastNonZeroRow];
                            board[lastNonZeroRow++][j] = board[i][j];
                            board[i][j] = 0;
                            mergeValue = board[i][j];
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveLeft() {
            boolean boardChanged = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int lastNonZeroCol = 0;
                int mergeValue = 0;
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0) {
                        if (mergeValue > 0 && board[i][j] == mergeValue) {
                            board[i][lastNonZeroCol - 1] *= 2;
                            board[i][j] = 0;
                            score += mergeValue * 2;
                            lastNonZeroCol--;
                            mergeValue = 0;
                            boardChanged = true;
                        } else {
                            boardChanged |= board[i][j] != board[i][lastNonZeroCol];
                            board[i][lastNonZeroCol++] = board[i][j];
                            board[i][j] = 0;
                            mergeValue = board[i][j];
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveRight() {
            boolean boardChanged = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int lastNonZeroCol = BOARD_SIZE - 1;
                int mergeValue = 0;
                for (int j = BOARD_SIZE - 1; j >= 0; j--) {
                    if (board[i][j] != 0) {
                        if (mergeValue > 0 && board[i][j] == mergeValue) {
                            board[i][lastNonZeroCol + 1] *= 2;
                            board[i][j] = 0;
                            score += mergeValue * 2;
                            lastNonZeroCol++;
                            mergeValue = 0;
                            boardChanged = true;
                        } else {
                            boardChanged |= board[i][j] != board[i][lastNonZeroCol];
                            board[i][lastNonZeroCol--] = board[i][j];
                            board[i][j] = 0;
                            mergeValue = board[i][j];
                        }
                    }
                }
            }
            return boardChanged;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}