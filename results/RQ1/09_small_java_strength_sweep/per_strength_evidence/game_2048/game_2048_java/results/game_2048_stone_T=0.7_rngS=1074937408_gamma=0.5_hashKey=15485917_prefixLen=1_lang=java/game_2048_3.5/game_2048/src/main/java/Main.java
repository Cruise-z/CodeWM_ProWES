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
            for (int col = 0; col < BOARD_SIZE; col++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                List<Integer> newColumn = mergeTiles(nonZeroValues);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (row < newColumn.size()) {
                        if (newColumn.get(row) != board[row][col]) {
                            moved = true;
                        }
                        board[row][col] = newColumn.get(row);
                    } else {
                        board[row][col] = 0;
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                List<Integer> newColumn = mergeTiles(nonZeroValues);
                Collections.reverse(newColumn);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (row < newColumn.size()) {
                        if (newColumn.get(row) != board[BOARD_SIZE - 1 - row][col]) {
                            moved = true;
                        }
                        board[BOARD_SIZE - 1 - row][col] = newColumn.get(row);
                    } else {
                        board[BOARD_SIZE - 1 - row][col] = 0;
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                List<Integer> newRow = mergeTiles(nonZeroValues);
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (col < newRow.size()) {
                        if (newRow.get(col) != board[row][col]) {
                            moved = true;
                        }
                        board[row][col] = newRow.get(col);
                    } else {
                        board[row][col] = 0;
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                List<Integer> newRow = mergeTiles(nonZeroValues);
                Collections.reverse(newRow);
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (col < newRow.size()) {
                        if (newRow.get(col) != board[row][BOARD_SIZE - 1 - col]) {
                            moved = true;
                        }
                        board[row][BOARD_SIZE - 1 - col] = newRow.get(col);
                    } else {
                        board[row][BOARD_SIZE - 1 - col] = 0;
                    }
                }
            }
            return moved;
        }

        private List<Integer> mergeTiles(List<Integer> tiles) {
            List<Integer> mergedTiles = new ArrayList<>();
            for (int i = 0; i < tiles.size(); ) {
                int value = tiles.get(i);
                if (i + 1 < tiles.size() && tiles.get(i).equals(tiles.get(i + 1))) {
                    value *= 2;
                    this.score += value;
                    i += 2;
                } else {
                    i++;
                }
                mergedTiles.add(value);
            }
            return mergedTiles;
        }

        private boolean canMove() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                    if (i > 0 && board[i - 1][j] == board[i][j]) {
                        return true;
                    }
                    if (i < BOARD_SIZE - 1 && board[i + 1][j] == board[i][j]) {
                        return true;
                    }
                    if (j > 0 && board[i][j - 1] == board[i][j]) {
                        return true;
                    }
                    if (j < BOARD_SIZE - 1 && board[i][j + 1] == board[i][j]) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}