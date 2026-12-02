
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
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copy[i], 0, 4);
            }
            return copy;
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
                for (int j = 0; j < 4; j++) {
                    if (canMerge(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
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

        public void reset() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || Arrays.stream(board).anyMatch(row -> row.length != 4)) {
                throw new IllegalArgumentException("Board must be a 4x4 array.");
            }
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        int targetRow = row;
                        while (targetRow > 0 && board[targetRow - 1][col] == 0) {
                            targetRow--;
                        }
                        if (targetRow > 0 && board[targetRow - 1][col] == board[row][col] && lastMergedRow != targetRow - 1) {
                            board[targetRow - 1][col] *= 2;
                            score += board[targetRow - 1][col];
                            board[row][col] = 0;
                            lastMergedRow = targetRow - 1;
                            moved = true;
                        } else if (targetRow != row) {
                            board[targetRow][col] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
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
                        int targetRow = row;
                        while (targetRow < 3 && board[targetRow + 1][col] == 0) {
                            targetRow++;
                        }
                        if (targetRow < 3 && board[targetRow + 1][col] == board[row][col] && lastMergedRow != targetRow + 1) {
                            board[targetRow + 1][col] *= 2;
                            score += board[targetRow + 1][col];
                            board[row][col] = 0;
                            lastMergedRow = targetRow + 1;
                            moved = true;
                        } else if (targetRow != row) {
                            board[targetRow][col] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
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
                        int targetCol = col;
                        while (targetCol > 0 && board[row][targetCol - 1] == 0) {
                            targetCol--;
                        }
                        if (targetCol > 0 && board[row][targetCol - 1] == board[row][col] && lastMergedCol != targetCol - 1) {
                            board[row][targetCol - 1] *= 2;
                            score += board[row][targetCol - 1];
                            board[row][col] = 0;
                            lastMergedCol = targetCol - 1;
                            moved = true;
                        } else if (targetCol != col) {
                            board[row][targetCol] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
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
                        int targetCol = col;
                        while (targetCol < 3 && board[row][targetCol + 1] == 0) {
                            targetCol++;
                        }
                        if (targetCol < 3 && board[row][targetCol + 1] == board[row][col] && lastMergedCol != targetCol + 1) {
                            board[row][targetCol + 1] *= 2;
                            score += board[row][targetCol + 1];
                            board[row][col] = 0;
                            lastMergedCol = targetCol + 1;
                            moved = true;
                        } else if (targetCol != col) {
                            board[row][targetCol] = board[row][col];
                            board[row][col] = 0;
                            moved = true;
                        }
                    }
                }
            }
            return moved;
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

        private boolean canMerge(int row, int col) {
            if (row > 0 && board[row][col] == board[row - 1][col]) {
                return true;
            }
            if (row < 3 && board[row][col] == board[row + 1][col]) {
                return true;
            }
            if (col > 0 && board[row][col] == board[row][col - 1]) {
                return true;
            }
            if (col < 3 && board[row][col] == board[row][col + 1]) {
                return true;
            }
            return false;
        }

        private void spawnTile() {
            if (!hasEmptyCell()) {
                return;
            }
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        count++;
                    }
                }
            }
            int targetIndex = rng.nextInt(count);
            int index = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (index == targetIndex) {
                            board[i][j] = value;
                            return;
                        }
                        index++;
                    }
                }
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