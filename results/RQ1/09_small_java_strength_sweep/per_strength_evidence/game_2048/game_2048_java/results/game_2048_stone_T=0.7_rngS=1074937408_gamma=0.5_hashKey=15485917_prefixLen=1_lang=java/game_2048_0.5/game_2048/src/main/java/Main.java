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
            spawnTwoTiles();
        }

        public int[][] getBoard() {
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
            }
            return boardCopy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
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
            if (hasEmptyCell()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == board[i][j + 1] || board[j][i] == board[j + 1][i]) {
                        return false;
                    }
                }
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
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        count++;
                    }
                }
            }
            if (count == 0) {
                return;
            }
            int index = rng.nextInt(count);
            count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (count == index) {
                            board[i][j] = value;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private void spawnTwoTiles() {
            spawnTile();
            spawnTile();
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

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        int targetRow = row;
                        while (targetRow > 0 && board[targetRow - 1][col] == 0) {
                            targetRow--;
                        }
                        if (board[targetRow][col] == board[row][col] && lastMergedRow != targetRow - 1) {
                            board[targetRow][col] *= 2;
                            score += board[targetRow][col];
                            board[row][col] = 0;
                            lastMergedRow = targetRow;
                            changed = true;
                        } else if (targetRow != row) {
                            board[targetRow][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        int targetRow = row;
                        while (targetRow < 3 && board[targetRow + 1][col] == 0) {
                            targetRow++;
                        }
                        if (board[targetRow][col] == board[row][col] && lastMergedRow != targetRow + 1) {
                            board[targetRow][col] *= 2;
                            score += board[targetRow][col];
                            board[row][col] = 0;
                            lastMergedRow = targetRow;
                            changed = true;
                        } else if (targetRow != row) {
                            board[targetRow][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        int targetCol = col;
                        while (targetCol > 0 && board[row][targetCol - 1] == 0) {
                            targetCol--;
                        }
                        if (board[row][targetCol] == board[row][col] && lastMergedCol != targetCol - 1) {
                            board[row][targetCol] *= 2;
                            score += board[row][targetCol];
                            board[row][col] = 0;
                            lastMergedCol = targetCol;
                            changed = true;
                        } else if (targetCol != col) {
                            board[row][targetCol] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        int targetCol = col;
                        while (targetCol < 3 && board[row][targetCol + 1] == 0) {
                            targetCol++;
                        }
                        if (board[row][targetCol] == board[row][col] && lastMergedCol != targetCol + 1) {
                            board[row][targetCol] *= 2;
                            score += board[row][targetCol];
                            board[row][col] = 0;
                            lastMergedCol = targetCol;
                            changed = true;
                        } else if (targetCol != col) {
                            board[row][targetCol] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}