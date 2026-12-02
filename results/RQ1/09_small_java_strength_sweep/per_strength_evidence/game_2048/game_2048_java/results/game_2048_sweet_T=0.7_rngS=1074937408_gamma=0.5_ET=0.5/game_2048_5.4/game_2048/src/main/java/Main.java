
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
            return copyBoard(board);
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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

        public void reset() {
            // Resets to initial deterministic state.
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            this.board = copyBoard(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            return performMove(true, true);
        }

        private boolean moveDown() {
            return performMove(true, false);
        }

        private boolean moveLeft() {
            return performMove(false, true);
        }

        private boolean moveRight() {
            return performMove(false, false);
        }

        private boolean performMove(boolean vertical, boolean forward) {
            boolean moved = false;
            for (int i = 0; i < 4; i++) {
                ArrayList<Integer> line = new ArrayList<>();
                if (vertical) {
                    for (int j = 0; j < 4; j++) {
                        if (board[j][i] != 0) {
                            line.add(board[j][i]);
                        }
                    }
                } else {
                    for (int j = 0; j < 4; j++) {
                        if (board[i][j] != 0) {
                            line.add(board[i][j]);
                        }
                    }
                }

                ArrayList<Integer> mergedLine = merge(line);

                if (!line.equals(mergedLine)) {
                    moved = true;
                }

                if (vertical) {
                    for (int j = 0; j < 4; j++) {
                        board[j][i] = (j < mergedLine.size()) ? mergedLine.get(j) : 0;
                    }
                } else {
                    for (int j = 0; j < 4; j++) {
                        board[i][j] = (j < mergedLine.size()) ? mergedLine.get(j) : 0;
                    }
                }
            }
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
        }

        private ArrayList<Integer> merge(ArrayList<Integer> line) {
            if (line.isEmpty()) {
                return new ArrayList<>();
            }
            ArrayList<Integer> mergedLine = new ArrayList<>();
            Collections.reverse(line);
            for (int i = 0; i < line.size(); i++) {
                if (i == line.size() - 1 || !line.get(i).equals(line.get(i + 1))) {
                    mergedLine.add(line.get(i));
                } else {
                    mergedLine.add(line.get(i) * 2);
                    score += line.get(i) * 2;
                    i++;
                }
            }
            Collections.reverse(mergedLine);
            return mergedLine;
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

        private void spawn() {
            if (isFull()) {
                return;
            }
            List<Integer> emptyPositions = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions.add(r * 4 + c);
                    }
                }
            }
            int idx = rng.nextInt(emptyPositions.size());
            int emptyCell = emptyPositions.get(idx);
            int newRow = emptyCell / 4;
            int newCol = emptyCell % 4;
            board[newRow][newCol] = (rng.nextInt(10) == 0) ? 4 : 2;
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copy = new int[board.length][board[0].length];
            for (int r = 0; r < board.length; r++) {
                System.arraycopy(board[r], 0, copy[r], 0, board[r].length);
            }
            return copy;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}