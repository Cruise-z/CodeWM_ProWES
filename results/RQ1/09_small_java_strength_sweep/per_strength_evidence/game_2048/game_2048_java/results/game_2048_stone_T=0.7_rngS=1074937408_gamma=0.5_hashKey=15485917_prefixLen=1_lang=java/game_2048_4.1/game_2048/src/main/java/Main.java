import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private int[][] board;
        private int score;
        private boolean spawnEnabled;
        private Random rng;

        public Game() {
            this.rng = new Random(123456789L);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawnTwoTiles();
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
            if (!isFull()) {
                return false;
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (canTileMove(i, j)) {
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
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
            if (moved && spawnEnabled) {
                spawnOneTile();
            }
            return moved;
        }

        public void reset() {
            this.rng.setSeed(123456789L);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board size must be 4x4");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnOneTile();
            spawnOneTile();
        }

        private void spawnOneTile() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int[] cell = emptyCells.get(rng.nextInt(emptyCells.size()));
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[cell[0]][cell[1]] = value;
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] row = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    row[r] = board[r][c];
                }
                int[] newRow = slideTiles(row);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (newRow[r] != row[r]) {
                        moved = true;
                    }
                    board[r][c] = newRow[r];
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] row = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    row[r] = board[BOARD_SIZE - 1 - r][c];
                }
                int[] newRow = slideTiles(row);
                Collections.reverse(List.of(newRow));
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (newRow[r] != board[BOARD_SIZE - 1 - r][c]) {
                        moved = true;
                    }
                    board[BOARD_SIZE - 1 - r][c] = newRow[r];
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = board[r];
                int[] newRow = slideTiles(row);
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (newRow[c] != row[c]) {
                        moved = true;
                    }
                    board[r][c] = newRow[c];
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                for (int c = 0; c < BOARD_SIZE; c++) {
                    row[c] = board[r][BOARD_SIZE - 1 - c];
                }
                int[] newRow = slideTiles(row);
                Collections.reverse(List.of(newRow));
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (newRow[c] != board[r][BOARD_SIZE - 1 - c]) {
                        moved = true;
                    }
                    board[r][BOARD_SIZE - 1 - c] = newRow[c];
                }
            }
            return moved;
        }

        private int[] slideTiles(int[] row) {
            int[] newRow = new int[BOARD_SIZE];
            int index = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (row[i] != 0) {
                    if (index > 0 && newRow[index - 1] == row[i]) {
                        newRow[index - 1] *= 2;
                        score += newRow[index - 1];
                        index--;
                    } else {
                        newRow[index] = row[i];
                    }
                    index++;
                }
            }
            return newRow;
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

        private boolean canTileMove(int r, int c) {
            int value = board[r][c];
            if (r > 0 && board[r - 1][c] == value) return true;
            if (r < BOARD_SIZE - 1 && board[r + 1][c] == value) return true;
            if (c > 0 && board[r][c - 1] == value) return true;
            if (c < BOARD_SIZE - 1 && board[r][c + 1] == value) return true;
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