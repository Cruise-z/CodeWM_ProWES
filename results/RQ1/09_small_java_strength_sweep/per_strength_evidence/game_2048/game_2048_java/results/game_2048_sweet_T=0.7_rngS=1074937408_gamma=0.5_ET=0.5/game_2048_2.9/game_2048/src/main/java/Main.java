
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (123456789L).
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isFull()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (r < 3 && board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                    if (c < 3 && board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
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
                spawn();
            }
            return moved;
        }

        public void reset() {
            // Resets to initial deterministic state.
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                ArrayList<Integer> column = new ArrayList<>();
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        column.add(board[r][c]);
                    }
                }
                if (column.size() > 0) {
                    for (int i = 0; i < column.size() - 1; i++) {
                        if (column.get(i).equals(column.get(i + 1))) {
                            column.set(i, column.get(i) * 2);
                            score += column.get(i);
                            column.remove(i + 1);
                        }
                    }
                    for (int r = 0; r < 4; r++) {
                        board[r][c] = (r < column.size()) ? column.get(r) : 0;
                    }
                    if (column.size() != 4) {
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                ArrayList<Integer> column = new ArrayList<>();
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        column.add(board[r][c]);
                    }
                }
                if (column.size() > 0) {
                    for (int i = 0; i < column.size() - 1; i++) {
                        if (column.get(i).equals(column.get(i + 1))) {
                            column.set(i, column.get(i) * 2);
                            score += column.get(i);
                            column.remove(i + 1);
                        }
                    }
                    for (int r = 3; r >= 0; r--) {
                        board[r][c] = (r >= 4 - column.size()) ? column.get(3 - r) : 0;
                    }
                    if (column.size() != 4) {
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                ArrayList<Integer> row = new ArrayList<>();
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        row.add(board[r][c]);
                    }
                }
                if (row.size() > 0) {
                    for (int i = 0; i < row.size() - 1; i++) {
                        if (row.get(i).equals(row.get(i + 1))) {
                            row.set(i, row.get(i) * 2);
                            score += row.get(i);
                            row.remove(i + 1);
                        }
                    }
                    for (int c = 0; c < 4; c++) {
                        board[r][c] = (c < row.size()) ? row.get(c) : 0;
                    }
                    if (row.size() != 4) {
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                ArrayList<Integer> row = new ArrayList<>();
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        row.add(board[r][c]);
                    }
                }
                if (row.size() > 0) {
                    for (int i = 0; i < row.size() - 1; i++) {
                        if (row.get(i).equals(row.get(i + 1))) {
                            row.set(i, row.get(i) * 2);
                            score += row.get(i);
                            row.remove(i + 1);
                        }
                    }
                    for (int c = 3; c >= 0; c--) {
                        board[r][c] = (c >= 4 - row.size()) ? row.get(3 - c) : 0;
                    }
                    if (row.size() != 4) {
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean isFull() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private void spawn() {
            if (!isFull()) {
                List<Integer> emptyCells = new ArrayList<>();
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0) {
                            emptyCells.add(r * 4 + c);
                        }
                    }
                }
                if (!emptyCells.isEmpty()) {
                    int index = rng.nextInt(emptyCells.size());
                    int value = (rng.nextInt(10) == 0) ? 4 : 2;
                    int pos = emptyCells.get(index);
                    board[pos / 4][pos % 4] = value;
                }
            }
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}