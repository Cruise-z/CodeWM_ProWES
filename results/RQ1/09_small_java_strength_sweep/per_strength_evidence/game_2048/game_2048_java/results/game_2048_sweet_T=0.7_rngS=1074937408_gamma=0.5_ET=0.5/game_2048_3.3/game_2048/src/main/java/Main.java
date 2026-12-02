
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

        private void spawn() {
            // Determines the position and value of the new tile.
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
                int row = index / 4;
                int col = index % 4;
                board[row][col] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int newRow = findNewRowUp(r, c);
                        if (newRow != r) {
                            moved = true;
                        }
                        if (newRow > 0 && board[newRow - 1][c] == board[newRow][c] && newRow - 1 != lastMergedRow) {
                            board[newRow - 1][c] += board[newRow][c];
                            score += board[newRow - 1][c];
                            board[newRow][c] = 0;
                            lastMergedRow = newRow - 1;
                            moved = true;
                        } else if (newRow != r) {
                            board[newRow][c] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int newRow = findNewRowDown(r, c);
                        if (newRow != r) {
                            moved = true;
                        }
                        if (newRow < 3 && board[newRow + 1][c] == board[newRow][c] && newRow + 1 != lastMergedRow) {
                            board[newRow + 1][c] += board[newRow][c];
                            score += board[newRow + 1][c];
                            board[newRow][c] = 0;
                            lastMergedRow = newRow + 1;
                            moved = true;
                        } else if (newRow != r) {
                            board[newRow][c] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int newCol = findNewColLeft(r, c);
                        if (newCol != c) {
                            moved = true;
                        }
                        if (newCol > 0 && board[r][newCol - 1] == board[r][newCol] && newCol - 1 != lastMergedCol) {
                            board[r][newCol - 1] += board[r][newCol];
                            score += board[r][newCol - 1];
                            board[r][newCol] = 0;
                            lastMergedCol = newCol - 1;
                            moved = true;
                        } else if (newCol != c) {
                            board[r][newCol] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int newCol = findNewColRight(r, c);
                        if (newCol != c) {
                            moved = true;
                        }
                        if (newCol < 3 && board[r][newCol + 1] == board[r][newCol] && newCol + 1 != lastMergedCol) {
                            board[r][newCol + 1] += board[r][newCol];
                            score += board[r][newCol + 1];
                            board[r][newCol] = 0;
                            lastMergedCol = newCol + 1;
                            moved = true;
                        } else if (newCol != c) {
                            board[r][newCol] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return moved;
        }

        private int findNewRowUp(int row, int col) {
            for (int r = row - 1; r >= 0; r--) {
                if (board[r][col] != 0) {
                    return r + 1;
                }
            }
            return 0;
        }

        private int findNewRowDown(int row, int col) {
            for (int r = row + 1; r < 4; r++) {
                if (board[r][col] != 0) {
                    return r - 1;
                }
            }
            return 3;
        }

        private int findNewColLeft(int row, int col) {
            for (int c = col - 1; c >= 0; c--) {
                if (board[row][c] != 0) {
                    return c + 1;
                }
            }
            return 0;
        }

        private int findNewColRight(int row, int col) {
            for (int c = col + 1; c < 4; c++) {
                if (board[row][c] != 0) {
                    return c - 1;
                }
            }
            return 3;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}