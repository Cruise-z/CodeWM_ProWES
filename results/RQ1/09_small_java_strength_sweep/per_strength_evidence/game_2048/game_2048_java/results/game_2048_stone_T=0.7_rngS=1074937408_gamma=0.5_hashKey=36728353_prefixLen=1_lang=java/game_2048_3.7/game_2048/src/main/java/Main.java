import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, copy[i], 0, BOARD_SIZE);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] >= 2048) {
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
            boolean boardChanged = false;
            switch (dir) {
                case UP:
                    boardChanged = moveUp();
                    break;
                case DOWN:
                    boardChanged = moveDown();
                    break;
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    boardChanged = moveRight();
                    break;
            }
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            this.board = Arrays.copyOf(board, BOARD_SIZE);
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) {
                        emptyCells.add(new int[]{row, col});
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int[] pos = emptyCells.get(rng.nextInt(emptyCells.size()));
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[pos[0]][pos[1]] = value;
            }
        }

        private boolean canMove() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) {
                        return true;
                    }
                    if (row < BOARD_SIZE - 1 && board[row][col] == board[row + 1][col]) {
                        return true;
                    }
                    if (col < BOARD_SIZE - 1 && board[row][col] == board[row][col + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveLine(int[] line) {
            int lastMergedPosition = -2;
            boolean moved = false;
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (line[i] != 0 && line[i] == line[i + 1] && i != lastMergedPosition) {
                    line[i] *= 2;
                    score += line[i];
                    line[i + 1] = 0;
                    moved = true;
                    lastMergedPosition = i;
                }
            }
            int[] newLine = new int[BOARD_SIZE];
            int j = 0;
            for (int num : line) {
                if (num != 0) {
                    newLine[j++] = num;
                }
            }
            if (!Arrays.equals(line, newLine)) {
                moved = true;
            }
            System.arraycopy(newLine, 0, line, 0, BOARD_SIZE);
            return moved;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                if (moveLine(column)) {
                    moved = true;
                }
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = column[row];
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                if (moveLine(reverseArray(column))) {
                    moved = true;
                }
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = reverseArray(column)[row];
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] rowValues = board[row];
                if (moveLine(rowValues)) {
                    moved = true;
                }
                board[row] = rowValues;
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] rowValues = board[row];
                if (moveLine(reverseArray(rowValues))) {
                    moved = true;
                }
                board[row] = reverseArray(rowValues);
            }
            return moved;
        }

        private int[] reverseArray(int[] array) {
            int[] reversed = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                reversed[i] = array[array.length - 1 - i];
            }
            return reversed;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}