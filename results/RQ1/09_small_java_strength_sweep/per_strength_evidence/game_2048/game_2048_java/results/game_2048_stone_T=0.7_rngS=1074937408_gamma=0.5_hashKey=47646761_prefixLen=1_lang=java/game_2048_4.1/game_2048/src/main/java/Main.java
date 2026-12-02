import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long RANDOM_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng = new Random(RANDOM_SEED);
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, BOARD_SIZE);
            }
            return copiedBoard;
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
            if (!isFull() || canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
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
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(RANDOM_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int currentIndex = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (currentIndex == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean canMove(Direction dir) {
            switch (dir) {
                case UP:
                    return canMoveUp();
                case DOWN:
                    return canMoveDown();
                case LEFT:
                    return canMoveLeft();
                case RIGHT:
                    return canMoveRight();
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0 && (board[row - 1][col] == 0 || board[row - 1][col] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0 && (board[row + 1][col] == 0 || board[row + 1][col] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0 && (board[row][col - 1] == 0 || board[row][col - 1] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0 && (board[row][col + 1] == 0 || board[row][col + 1] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int firstEmptyRow = -1;
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (board[row][col] == 0) {
                        if (firstEmptyRow == -1) {
                            firstEmptyRow = row;
                        }
                    } else if (firstEmptyRow != -1) {
                        board[firstEmptyRow][col] = board[row][col];
                        board[row][col] = 0;
                        changed = true;
                        row = firstEmptyRow; // Move to newly empty row
                        firstEmptyRow++;
                    }
                }
                for (int row = 0; row < BOARD_SIZE - 1; row++) {
                    if (board[row][col] == board[row + 1][col]) {
                        board[row][col] *= 2;
                        score += board[row][col];
                        board[row + 1][col] = 0;
                        changed = true;
                        if (firstEmptyRow != -1 && firstEmptyRow > row + 1) {
                            firstEmptyRow--;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int firstEmptyRow = -1;
                for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                    if (board[row][col] == 0) {
                        if (firstEmptyRow == -1) {
                            firstEmptyRow = row;
                        }
                    } else if (firstEmptyRow != -1) {
                        board[firstEmptyRow][col] = board[row][col];
                        board[row][col] = 0;
                        changed = true;
                        row = firstEmptyRow; // Move to newly empty row
                        firstEmptyRow--;
                    }
                }
                for (int row = BOARD_SIZE - 1; row > 0; row--) {
                    if (board[row][col] == board[row - 1][col]) {
                        board[row][col] *= 2;
                        score += board[row][col];
                        board[row - 1][col] = 0;
                        changed = true;
                        if (firstEmptyRow != -1 && firstEmptyRow < row - 1) {
                            firstEmptyRow++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int firstEmptyCol = -1;
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) {
                        if (firstEmptyCol == -1) {
                            firstEmptyCol = col;
                        }
                    } else if (firstEmptyCol != -1) {
                        board[row][firstEmptyCol] = board[row][col];
                        board[row][col] = 0;
                        changed = true;
                        col = firstEmptyCol; // Move to newly empty col
                        firstEmptyCol++;
                    }
                }
                for (int col = 0; col < BOARD_SIZE - 1; col++) {
                    if (board[row][col] == board[row][col + 1]) {
                        board[row][col] *= 2;
                        score += board[row][col];
                        board[row][col + 1] = 0;
                        changed = true;
                        if (firstEmptyCol != -1 && firstEmptyCol > col + 1) {
                            firstEmptyCol--;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int firstEmptyCol = -1;
                for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                    if (board[row][col] == 0) {
                        if (firstEmptyCol == -1) {
                            firstEmptyCol = col;
                        }
                    } else if (firstEmptyCol != -1) {
                        board[row][firstEmptyCol] = board[row][col];
                        board[row][col] = 0;
                        changed = true;
                        col = firstEmptyCol; // Move to newly empty col
                        firstEmptyCol--;
                    }
                }
                for (int col = BOARD_SIZE - 1; col > 0; col--) {
                    if (board[row][col] == board[row][col - 1]) {
                        board[row][col] *= 2;
                        score += board[row][col];
                        board[row][col - 1] = 0;
                        changed = true;
                        if (firstEmptyCol != -1 && firstEmptyCol < col - 1) {
                            firstEmptyCol++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean isFull() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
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