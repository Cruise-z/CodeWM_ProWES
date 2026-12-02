
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            init();
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        private void init() {
            board = new int[4][4];
        }

        public int[][] getBoard() {
            return copyBoard(board);
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copiedBoard = new int[ board.length][];
            for (int i = 0; i < board.length; i++) {
                copiedBoard[i] = Arrays.copyOf(board[i], board[i].length);
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int[] row : board) {
                for (int num : row) {
                    if (num >= 2048) {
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
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (r + 1 < 4 && board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                    if (c + 1 < 4 && board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean isFull() {
            for (int[] row : board) {
                for (int num : row) {
                    if (num == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            switch (dir) {
                case UP:
                    return moveUp();
                case DOWN:
                    return moveDown();
                case LEFT:
                    return moveLeft();
                case RIGHT:
                    return moveRight();
                default:
                    return false;
            }
        }

        private boolean moveUp() {
            return collapseAndMergeRows(true);
        }

        private boolean moveDown() {
            reverseRows();
            boolean moved = collapseAndMergeRows(true);
            reverseRows();
            return moved;
        }

        private boolean moveLeft() {
            return collapseAndMergeColumns(true);
        }

        private boolean moveRight() {
            reverseColumns();
            boolean moved = collapseAndMergeColumns(true);
            reverseColumns();
            return moved;
        }

        private boolean collapseAndMergeRows(boolean forward) {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                if (forward) {
                    for (int row = 0; row < 4; row++) {
                        moveTilesToSide(row, col, forward);
                    }
                } else {
                    for (int row = 3; row >= 0; row--) {
                        moveTilesToSide(row, col, forward);
                    }
                }
            }
            return moved;
        }

        private boolean collapseAndMergeColumns(boolean forward) {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                if (forward) {
                    for (int col = 0; col < 4; col++) {
                        moveTilesToSide(row, col, forward);
                    }
                } else {
                    for (int col = 3; col >= 0; col--) {
                        moveTilesToSide(row, col, forward);
                    }
                }
            }
            return moved;
        }

        private void moveTilesToSide(int row, int col, boolean forward) {
            if (board[row][col] > 0) {
                if (forward) {
                    for (int r = row - 1; r >= 0; r--) {
                        if (board[r][col] == 0) {
                            board[r][col] = board[row][col];
                            board[row][col] = 0;
                            row = r;
                        } else if (board[r][col] == board[row][col]) {
                            board[r][col] += board[row][col];
                            board[row][col] = 0;
                            score += board[r][col];
                            break;
                        } else {
                            break;
                        }
                    }
                } else {
                    for (int r = row + 1; r < 4; r++) {
                        if (board[r][col] == 0) {
                            board[r][col] = board[row][col];
                            board[row][col] = 0;
                            row = r;
                        } else if (board[r][col] == board[row][col]) {
                            board[r][col] += board[row][col];
                            board[row][col] = 0;
                            score += board[r][col];
                            break;
                        } else {
                            break;
                        }
                    }
                }
            }
        }

        private void reverseRows() {
            for (int r = 0; r < 2; r++) {
                exchangeRows(r, 3 - r);
            }
        }

        private void exchnageRows(int row1, int row2) {
            int[] temp = board[row1];
            board[row1] = board[row2];
            board[row2] = temp;
        }

        private void reverseColumns() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 2; c++) {
                    exchangeElements(r, c, r, 3 - c);
                }
            }
        }

        private void exchangeElements(int row1, int col1, int row2, int col2) {
            int temp = board[row1][col1];
            board[row1][col1] = board[row2][col2];
            board[row2][col2] = temp;
        }

        private void spawnTile() {
            List<Integer> emptyIndices = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyIndices.add(r * 4 + c);
                    }
                }
            }
            if (!emptyIndices.isEmpty()) {
                Integer index = emptyIndices.get(rng.nextInt(emptyIndices.size()));
                setCell(index / 4, index % 4, (rng.nextInt(10) == 0) ? 4 : 2);
            }
        }

        private void setCell(int row, int col, int value) {
            board[row][col] = value;
        }

        public void reset() {
            init();
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}