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
                    throw new IllegalArgumentException("Invalid direction");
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
                board[cell[0]][cell[1]] = (rng.nextInt(10) == 0) ? 4 : 2;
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
                List<Integer> mergedRow = mergeValues(nonZeroValues);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = (row < mergedRow.size()) ? mergedRow.get(row) : 0;
                    if (board[row][col] != nonZeroValues.getOrDefault(row, 0)) {
                        moved = true;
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
                List<Integer> mergedRow = mergeValues(nonZeroValues);
                Collections.reverse(mergedRow);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[BOARD_SIZE - 1 - row][col] = (row < mergedRow.size()) ? mergedRow.get(row) : 0;
                    if (board[BOARD_SIZE - 1 - row][col] != nonZeroValues.getOrDefault(BOARD_SIZE - 1 - row, 0)) {
                        moved = true;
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
                List<Integer> mergedRow = mergeValues(nonZeroValues);
                for (int col = 0; col < BOARD_SIZE; col++) {
                    board[row][col] = (col < mergedRow.size()) ? mergedRow.get(col) : 0;
                    if (board[row][col] != nonZeroValues.getOrDefault(col, 0)) {
                        moved = true;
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
                List<Integer> mergedRow = mergeValues(nonZeroValues);
                Collections.reverse(mergedRow);
                for (int col = 0; col < BOARD_SIZE; col++) {
                    board[row][BOARD_SIZE - 1 - col] = (col < mergedRow.size()) ? mergedRow.get(col) : 0;
                    if (board[row][BOARD_SIZE - 1 - col] != nonZeroValues.getOrDefault(BOARD_SIZE - 1 - col, 0)) {
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private List<Integer> mergeValues(List<Integer> values) {
            List<Integer> merged = new ArrayList<>();
            for (int i = 0; i < values.size(); i++) {
                int value = values.get(i);
                if (i + 1 < values.size() && values.get(i).equals(values.get(i + 1))) {
                    value += values.get(i);
                    score += value;
                    i++;
                }
                merged.add(value);
            }
            return merged;
        }

        private boolean canMove() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) {
                        return true;
                    }
                    if (row > 0 && board[row][col] == board[row - 1][col]) {
                        return true;
                    }
                    if (row < BOARD_SIZE - 1 && board[row][col] == board[row + 1][col]) {
                        return true;
                    }
                    if (col > 0 && board[row][col] == board[row][col - 1]) {
                        return true;
                    }
                    if (col < BOARD_SIZE - 1 && board[row][col] == board[row][col + 1]) {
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