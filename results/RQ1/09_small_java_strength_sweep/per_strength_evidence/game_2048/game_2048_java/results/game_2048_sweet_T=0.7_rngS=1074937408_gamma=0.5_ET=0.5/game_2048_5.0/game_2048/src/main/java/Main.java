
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
                for (int j = 0; j < 4; j++) {
                    int x = vertical ? (forward ? j : 3 - j) : i;
                    int y = vertical ? i : (forward ? j : 3 - j);
                    if (board[x][y] != 0) {
                        line.add(board[x][y]);
                    }
                }
                ArrayList<Integer> mergedLine = mergeLine(line);
                if (!line.equals(mergedLine)) {
                    moved = true;
                }
                if (vertical) {
                    for (int j = 0; j < 4; j++) {
                        int x = forward ? j : 3 - j;
                        board[x][i] = j < mergedLine.size() ? mergedLine.get(j) : 0;
                    }
                } else {
                    for (int j = 0; j < 4; j++) {
                        int y = forward ? j : 3 - j;
                        board[i][y] = j < mergedLine.size() ? mergedLine.get(j) : 0;
                    }
                }
            }
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
        }

        private ArrayList<Integer> mergeLine(List<Integer> line) {
            ArrayList<Integer> mergedLine = new ArrayList<>();
            for (int i = 0; i < line.size(); i++) {
                if (i + 1 < line.size() && line.get(i).equals(line.get(i + 1))) {
                    mergedLine.add(line.get(i) * 2);
                    score += line.get(i) * 2;
                    i++;
                } else {
                    mergedLine.add(line.get(i));
                }
            }
            return mergedLine;
        }

        private void spawn() {
            List<Integer> emptyCells = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(r * 4 + c);
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                Collections.shuffle(emptyCells, rng);
                int index = emptyCells.get(0);
                int x = index / 4;
                int y = index % 4;
                board[x][y] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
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

        private int[][] copyBoard(int[][] board) {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copy[r], 0, 4);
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