import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private int[][] board;
        private int score;
        private boolean spawnEnabled;
        private Random rng;

        public Game() {
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng = new Random(123456789L);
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
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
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
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if ((i > 0 && board[i][j] == board[i - 1][j]) ||
                        (i < 3 && board[i][j] == board[i + 1][j]) ||
                        (j > 0 && board[i][j] == board[i][j - 1]) ||
                        (j < 3 && board[i][j] == board[i][j + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean hasMoved = false;
            switch (dir) {
                case UP:
                    hasMoved = moveUp();
                    break;
                case DOWN:
                    hasMoved = moveDown();
                    break;
                case LEFT:
                    hasMoved = moveLeft();
                    break;
                case RIGHT:
                    hasMoved = moveRight();
                    break;
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
            if (hasMoved && spawnEnabled) {
                spawnOneTile();
            }
            return hasMoved;
        }

        public void reset() {
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Invalid board size");
            }
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnOneTile();
            spawnOneTile();
        }

        private void spawnOneTile() {
            List<int[]> emptyCells = getEmptyCells();
            if (!emptyCells.isEmpty()) {
                int[] cell = emptyCells.get(rng.nextInt(emptyCells.size()));
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[cell[0]][cell[1]] = value;
            }
        }

        private List<int[]> getEmptyCells() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }
            Collections.shuffle(emptyCells, rng);
            return emptyCells;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int[] row = new int[]{board[0][c], board[1][c], board[2][c], board[3][c]};
                int[] newRow = slideAndMerge(row);
                moved |= !equalRows(row, newRow);
                for (int r = 0; r < 4; r++) {
                    board[r][c] = newRow[r];
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int[] row = new int[]{board[3][c], board[2][c], board[1][c], board[0][c]};
                int[] newRow = slideAndMerge(row);
                moved |= !equalRows(row, newRow);
                for (int r = 0; r < 4; r++) {
                    board[3 - r][c] = newRow[r];
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int[] row = board[r];
                int[] newRow = slideAndMerge(row);
                moved |= !equalRows(row, newRow);
                board[r] = newRow;
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[]{board[r][3], board[r][2], board[r][1], board[r][0]};
                int[] newRow = slideAndMerge(row);
                moved |= !equalRows(row, newRow);
                for (int c = 0; c < 4; c++) {
                    board[r][3 - c] = newRow[c];
                }
            }
            return moved;
        }

        private int[] slideAndMerge(int[] row) {
            int[] newRow = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                int value = row[i];
                if (value != 0) {
                    if (index > 0 && newRow[index - 1] == value) {
                        newRow[index - 1] *= 2;
                        score += newRow[index - 1];
                    } else {
                        newRow[index] = value;
                        index++;
                    }
                }
            }
            return newRow;
        }

        private boolean equalRows(int[] row1, int[] row2) {
            if (row1.length != row2.length) {
                return false;
            }
            for (int i = 0; i < row1.length; i++) {
                if (row1[i] != row2[i]) {
                    return false;
                }
            }
            return true;
        }

        private boolean isFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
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