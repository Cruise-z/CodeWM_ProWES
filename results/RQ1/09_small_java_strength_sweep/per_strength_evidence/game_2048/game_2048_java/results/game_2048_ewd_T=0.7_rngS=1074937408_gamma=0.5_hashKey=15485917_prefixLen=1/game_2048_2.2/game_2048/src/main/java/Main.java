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
            boolean moved = false;
            switch (dir) {
                case UP:
                    moved = slideUp();
                    break;
                case DOWN:
                    moved = slideDown();
                    break;
                case LEFT:
                    moved = slideLeft();
                    break;
                case RIGHT:
                    moved = slideRight();
                    break;
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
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
            return emptyCells;
        }

        private boolean slideUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                List<Integer> mergedRow = mergeTiles(nonZeroValues);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = (row < mergedRow.size()) ? mergedRow.get(row) : 0;
                }
                moved |= !nonZeroValues.equals(mergedRow);
            }
            return moved;
        }

        private boolean slideDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                Collections.reverse(nonZeroValues);
                List<Integer> mergedRow = mergeTiles(nonZeroValues);
                Collections.reverse(mergedRow);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = (row < mergedRow.size()) ? mergedRow.get(row) : 0;
                }
                moved |= !nonZeroValues.equals(mergedRow);
            }
            return moved;
        }

        private boolean slideLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                List<Integer> mergedRow = mergeTiles(nonZeroValues);
                for (int col = 0; col < 4; col++) {
                    board[row][col] = (col < mergedRow.size()) ? mergedRow.get(col) : 0;
                }
                moved |= !nonZeroValues.equals(mergedRow);
            }
            return moved;
        }

        private boolean slideRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                Collections.reverse(nonZeroValues);
                List<Integer> mergedRow = mergeTiles(nonZeroValues);
                Collections.reverse(mergedRow);
                for (int col = 0; col < 4; col++) {
                    board[row][col] = (col < mergedRow.size()) ? mergedRow.get(col) : 0;
                }
                moved |= !nonZeroValues.equals(mergedRow);
            }
            return moved;
        }

        private List<Integer> mergeTiles(List<Integer> tiles) {
            List<Integer> mergedTiles = new ArrayList<>();
            for (int i = 0; i < tiles.size(); i++) {
                int value = tiles.get(i);
                if (i < tiles.size() - 1 && tiles.get(i).equals(tiles.get(i + 1))) {
                    value += tiles.get(i);
                    i++;
                    score += value;
                }
                mergedTiles.add(value);
            }
            return mergedTiles;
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