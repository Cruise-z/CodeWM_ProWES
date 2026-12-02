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
            boolean hasChanged = false;
            switch (dir) {
                case UP:
                    hasChanged = moveUp();
                    break;
                case DOWN:
                    hasChanged = moveDown();
                    break;
                case LEFT:
                    hasChanged = moveLeft();
                    break;
                case RIGHT:
                    hasChanged = moveRight();
                    break;
            }
            if (hasChanged && spawnEnabled) {
                spawnOneTile();
            }
            return hasChanged;
        }

        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTwoTiles();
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

        private void spawnTwoTiles() {
            spawnOneTile();
            spawnOneTile();
        }

        private void spawnOneTile() {
            List<int[]> emptyCells = getEmptyCells();
            if (!emptyCells.isEmpty()) {
                int[] cell = emptyCells.get(rng.nextInt(emptyCells.size()));
                board[cell[0]][cell[1]] = (rng.nextInt(10) == 0) ? 4 : 2;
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
            boolean hasChanged = false;
            for (int col = 0; col < 4; col++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                int newRow = 0;
                int mergeIndex = -1;
                for (Integer value : nonZeroValues) {
                    if (newRow > 0 && board[newRow - 1][col] == value && mergeIndex == -1) {
                        board[newRow - 1][col] *= 2;
                        score += board[newRow - 1][col];
                        mergeIndex = newRow - 1;
                    } else {
                        board[newRow++][col] = value;
                        mergeIndex = -1;
                    }
                }
                for (; newRow < 4; newRow++) {
                    board[newRow][col] = 0;
                }
                if (!nonZeroValues.isEmpty() && nonZeroValues.size() != newRow) {
                    hasChanged = true;
                }
            }
            return hasChanged;
        }

        private boolean moveDown() {
            boolean hasChanged = false;
            for (int col = 0; col < 4; col++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                int newRow = 3;
                int mergeIndex = -1;
                for (Integer value : nonZeroValues) {
                    if (newRow < 3 && board[newRow + 1][col] == value && mergeIndex == -1) {
                        board[newRow + 1][col] *= 2;
                        score += board[newRow + 1][col];
                        mergeIndex = newRow + 1;
                    } else {
                        board[newRow--][col] = value;
                        mergeIndex = -1;
                    }
                }
                for (; newRow >= 0; newRow--) {
                    board[newRow][col] = 0;
                }
                if (!nonZeroValues.isEmpty() && nonZeroValues.size() != 4 - newRow) {
                    hasChanged = true;
                }
            }
            return hasChanged;
        }

        private boolean moveLeft() {
            boolean hasChanged = false;
            for (int row = 0; row < 4; row++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                int newCol = 0;
                int mergeIndex = -1;
                for (Integer value : nonZeroValues) {
                    if (newCol > 0 && board[row][newCol - 1] == value && mergeIndex == -1) {
                        board[row][newCol - 1] *= 2;
                        score += board[row][newCol - 1];
                        mergeIndex = newCol - 1;
                    } else {
                        board[row][newCol++] = value;
                        mergeIndex = -1;
                    }
                }
                for (; newCol < 4; newCol++) {
                    board[row][newCol] = 0;
                }
                if (!nonZeroValues.isEmpty() && nonZeroValues.size() != newCol) {
                    hasChanged = true;
                }
            }
            return hasChanged;
        }

        private boolean moveRight() {
            boolean hasChanged = false;
            for (int row = 0; row < 4; row++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                int newCol = 3;
                int mergeIndex = -1;
                for (Integer value : nonZeroValues) {
                    if (newCol < 3 && board[row][newCol + 1] == value && mergeIndex == -1) {
                        board[row][newCol + 1] *= 2;
                        score += board[row][newCol + 1];
                        mergeIndex = newCol + 1;
                    } else {
                        board[row][newCol--] = value;
                        mergeIndex = -1;
                    }
                }
                for (; newCol >= 0; newCol--) {
                    board[row][newCol] = 0;
                }
                if (!nonZeroValues.isEmpty() && nonZeroValues.size() != 4 - newCol) {
                    hasChanged = true;
                }
            }
            return hasChanged;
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