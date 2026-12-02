import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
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
            if (canMove()) {
                return false;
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
                Collections.shuffle(emptyCells, rng);
                int[] cell = emptyCells.get(0);
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[cell[0]][cell[1]] = value;
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] rowValues = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    rowValues[row] = board[row][col];
                }
                int[] newRow = compress(rowValues);
                score += merge(newRow);
                newRow = compress(newRow);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (newRow[row] != rowValues[row]) {
                        moved = true;
                    }
                    board[row][col] = newRow[row];
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] rowValues = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    rowValues[row] = board[BOARD_SIZE - 1 - row][col];
                }
                int[] newRow = compress(rowValues);
                score += merge(newRow);
                newRow = compress(newRow);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (newRow[row] != rowValues[row]) {
                        moved = true;
                    }
                    board[BOARD_SIZE - 1 - row][col] = newRow[row];
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] rowValues = new int[BOARD_SIZE];
                for (int col = 0; col < BOARD_SIZE; col++) {
                    rowValues[col] = board[row][col];
                }
                int[] newRow = compress(rowValues);
                score += merge(newRow);
                newRow = compress(newRow);
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (newRow[col] != rowValues[col]) {
                        moved = true;
                    }
                    board[row][col] = newRow[col];
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] rowValues = new int[BOARD_SIZE];
                for (int col = 0; col < BOARD_SIZE; col++) {
                    rowValues[col] = board[row][BOARD_SIZE - 1 - col];
                }
                int[] newRow = compress(rowValues);
                score += merge(newRow);
                newRow = compress(newRow);
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (newRow[col] != rowValues[col]) {
                        moved = true;
                    }
                    board[row][BOARD_SIZE - 1 - col] = newRow[col];
                }
            }
            return moved;
        }

        private int[] compress(int[] row) {
            int[] newRow = new int[BOARD_SIZE];
            int index = 0;
            for (int value : row) {
                if (value != 0) {
                    newRow[index++] = value;
                }
            }
            return newRow;
        }

        private int merge(int[] row) {
            int mergeScore = 0;
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (row[i] == row[i + 1] && row[i] != 0) {
                    row[i] *= 2;
                    mergeScore += row[i];
                    row[i + 1] = 0;
                }
            }
            return mergeScore;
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
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}