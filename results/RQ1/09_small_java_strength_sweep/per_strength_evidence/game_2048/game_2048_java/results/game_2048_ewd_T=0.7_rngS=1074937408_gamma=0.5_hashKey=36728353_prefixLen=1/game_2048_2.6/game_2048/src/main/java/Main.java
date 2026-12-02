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
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng = new Random(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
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
            if (!isFull()) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (canMerge(r, c)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean moved = false;
            switch (dir) {
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        public void reset() {
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(DEFAULT_SEED);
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
            List<int[]> emptyTiles = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyTiles.add(new int[]{r, c});
                    }
                }
            }
            if (!emptyTiles.isEmpty()) {
                int[] pos = emptyTiles.get(rng.nextInt(emptyTiles.size()));
                board[pos[0]][pos[1]] = rng.nextInt(10) == 0 ? 4 : 2;
            }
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

        private boolean canMerge(int r, int c) {
            if (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1]) {
                return true;
            }
            if (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) {
                return true;
            }
            if (c > 0 && board[r][c] == board[r][c - 1]) {
                return true;
            }
            if (r > 0 && board[r][c] == board[r - 1][c]) {
                return true;
            }
            return false;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        for (int targetCol = 0; targetCol < c; targetCol++) {
                            if (board[r][targetCol] == 0 || (board[r][targetCol] == board[r][c] && lastMergedCol != targetCol)) {
                                if (board[r][targetCol] == 0) {
                                    board[r][targetCol] = board[r][c];
                                    board[r][c] = 0;
                                } else {
                                    board[r][targetCol] *= 2;
                                    board[r][c] = 0;
                                    score += board[r][targetCol];
                                    lastMergedCol = targetCol;
                                }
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
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = BOARD_SIZE;
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        for (int targetCol = BOARD_SIZE - 1; targetCol > c; targetCol--) {
                            if (board[r][targetCol] == 0 || (board[r][targetCol] == board[r][c] && lastMergedCol != targetCol)) {
                                if (board[r][targetCol] == 0) {
                                    board[r][targetCol] = board[r][c];
                                    board[r][c] = 0;
                                } else {
                                    board[r][targetCol] *= 2;
                                    board[r][c] = 0;
                                    score += board[r][targetCol];
                                    lastMergedCol = targetCol;
                                }
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        for (int targetRow = 0; targetRow < r; targetRow++) {
                            if (board[targetRow][c] == 0 || (board[targetRow][c] == board[r][c] && lastMergedRow != targetRow)) {
                                if (board[targetRow][c] == 0) {
                                    board[targetRow][c] = board[r][c];
                                    board[r][c] = 0;
                                } else {
                                    board[targetRow][c] *= 2;
                                    board[r][c] = 0;
                                    score += board[targetRow][c];
                                    lastMergedRow = targetRow;
                                }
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
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = BOARD_SIZE;
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        for (int targetRow = BOARD_SIZE - 1; targetRow > r; targetRow--) {
                            if (board[targetRow][c] == 0 || (board[targetRow][c] == board[r][c] && lastMergedRow != targetRow)) {
                                if (board[targetRow][c] == 0) {
                                    board[targetRow][c] = board[r][c];
                                    board[r][c] = 0;
                                } else {
                                    board[targetRow][c] *= 2;
                                    board[r][c] = 0;
                                    score += board[targetRow][c];
                                    lastMergedRow = targetRow;
                                }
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