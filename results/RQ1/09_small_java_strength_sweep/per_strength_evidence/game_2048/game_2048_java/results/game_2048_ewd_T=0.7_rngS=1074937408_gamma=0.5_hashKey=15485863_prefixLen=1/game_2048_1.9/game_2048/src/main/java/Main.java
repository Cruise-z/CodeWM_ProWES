import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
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
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copiedBoard[i] = Arrays.copyOf(board[i], 4);
            }
            return copiedBoard;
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
            if (hasEmptyCells()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if ((c < 3 && board[r][c] == board[r][c + 1]) || 
                        (r < 3 && board[r][c] == board[r + 1][c])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            switch (dir) {
                case UP:
                    changed = moveUp();
                    break;
                case DOWN:
                    changed = moveDown();
                    break;
                case LEFT:
                    changed = moveLeft();
                    break;
                case RIGHT:
                    changed = moveRight();
                    break;
            }
            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = {board[0][c], board[1][c], board[2][c], board[3][c]};
                changed |= slideAndMerge(column);
                board[0][c] = column[0];
                board[1][c] = column[1];
                board[2][c] = column[2];
                board[3][c] = column[3];
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = {board[3][c], board[2][c], board[1][c], board[0][c]};
                changed |= slideAndMerge(column);
                board[3][c] = column[0];
                board[2][c] = column[1];
                board[1][c] = column[2];
                board[0][c] = column[3];
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                changed |= slideAndMerge(board[r]);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = {board[r][3], board[r][2], board[r][1], board[r][0]};
                changed |= slideAndMerge(row);
                board[r][3] = row[0];
                board[r][2] = row[1];
                board[r][1] = row[2];
                board[r][0] = row[3];
            }
            return changed;
        }

        private boolean slideAndMerge(int[] line) {
            int[] nonZero = Arrays.stream(line).filter(n -> n != 0).toArray();
            boolean changed = nonZero.length != line.length;
            for (int i = 0; i < nonZero.length - 1; i++) {
                if (nonZero[i] == nonZero[i + 1]) {
                    nonZero[i] *= 2;
                    score += nonZero[i];
                    nonZero[i + 1] = 0;
                    changed = true;
                    i++;
                }
            }
            int[] newLine = new int[4];
            int index = 0;
            for (int num : nonZero) {
                if (num != 0) {
                    newLine[index++] = num;
                }
            }
            System.arraycopy(newLine, 0, line, 0, 4);
            return changed;
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawnTile() {
            if (!hasEmptyCells()) {
                return;
            }
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int index = rng.nextInt(16);
            while (true) {
                if (board[index / 4][index % 4] == 0) {
                    board[index / 4][index % 4] = value;
                    return;
                }
                index = (index + 1) % 16;
            }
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
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}