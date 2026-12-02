
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (123456789L).
        // Spawns exactly two tiles via the deterministic spawn algorithm.
        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        // Returns a defensive deep copy of the 4x4 board.
        public int[][] getBoard() {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copy[r], 0, 4);
            }
            return copy;
        }

        // Returns the cumulative score (sum of merged tile values across all moves).
        public int getScore() {
            return score;
        }

        // Returns true if any tile is at least 2048 (win condition).
        public boolean isWon() {
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
        public boolean isLost() {
            if (hasEmptyCells()) {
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

        // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move,
        // and score increases by sum of merged values in this move. Returns true if the board changed. After a change
        // and if spawnEnabled is true, spawns exactly one new tile deterministically. A no-op move does not spawn.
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
                spawn();
            }
            return moved;
        }

        // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG,
        // and spawns exactly two tiles deterministically.
        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled
        // according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4 || board[1].length != 4 || board[2].length != 4 || board[3].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawn() {
            List<Integer> emptyPositions = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions.add(r * 4 + c);
                    }
                }
            }
            if (!emptyPositions.isEmpty()) {
                Collections.shuffle(emptyPositions, rng);
                int position = emptyPositions.get(0);
                board[position / 4][position % 4] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }

        private boolean slideUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> column = new ArrayList<>(4);
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] > 0) {
                        column.add(board[r][c]);
                    }
                }
                if (slide(column)) {
                    for (int r = 0; r < 4; r++) {
                        board[r][c] = (r < column.size()) ? column.get(r) : 0;
                    }
                    moved = true;
                }
            }
            return moved;
        }

        private boolean slideDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> column = new ArrayList<>(4);
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] > 0) {
                        column.add(0, board[r][c]);
                    }
                }
                if (slide(column)) {
                    for (int r = 0; r < 4; r++) {
                        board[r][c] = (r >= 4 - column.size()) ? column.get(r + column.size() - 4) : 0;
                    }
                    moved = true;
                }
            }
            return moved;
        }

        private boolean slideLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> row = new ArrayList<>(4);
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] > 0) {
                        row.add(board[r][c]);
                    }
                }
                if (slide(row)) {
                    for (int c = 0; c < 4; c++) {
                        board[r][c] = (c < row.size()) ? row.get(c) : 0;
                    }
                    moved = true;
                }
            }
            return moved;
        }

        private boolean slideRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> row = new ArrayList<>(4);
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] > 0) {
                        row.add(0, board[r][c]);
                    }
                }
                if (slide(row)) {
                    for (int c = 0; c < 4; c++) {
                        board[r][c] = (c >= 4 - row.size()) ? row.get(c + row.size() - 4) : 0;
                    }
                    moved = true;
                }
            }
            return moved;
        }

        private boolean slide(List<Integer> list) {
            if (list.size() < 2) {
                return false;
            }
            List<Integer> merged = new ArrayList<>(4);
            for (int i = 0; i < list.size(); ) {
                if (i + 1 < list.size() && list.get(i).equals(list.get(i + 1))) {
                    merged.add(list.get(i) + list.get(++i));
                    score += list.get(i) + list.get(++i);
                } else {
                    merged.add(list.get(i++));
                }
            }
            if (merged.size() < 4) {
                while (merged.size() < 4) {
                    merged.add(0);
                }
            }
            return !merged.equals(new ArrayList<>(list));
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}