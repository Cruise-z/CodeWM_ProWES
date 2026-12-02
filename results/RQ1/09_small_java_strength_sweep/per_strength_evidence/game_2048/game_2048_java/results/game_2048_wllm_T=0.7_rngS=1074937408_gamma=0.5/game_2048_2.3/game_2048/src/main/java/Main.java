
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately without reading input or exiting the JVM.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (123456789L). Spawns exactly two tiles via the deterministic spawn algorithm.
        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        // Returns a defensive deep copy of the 4x4 board. Zero denotes empty cells.
        public int[][] getBoard() {
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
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

        // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move. Returns true if the board changed. After a change and if spawnEnabled is true, spawns exactly one new tile deterministically. A no-op move does not spawn.
        public boolean move(Direction dir) {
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
                spawnTile();
            }
            return moved;
        }

        // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
        public void reset() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4 || board[1].length != 4 || board[2].length != 4 || board[3].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1; // To ensure one merge per column
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0; // Clear current position

                        // Move as far up as possible
                        int newRow = Math.max(0, findFirstZeroAbove(r, c));

                        // Check for merge
                        if (newRow > 0 && board[newRow - 1][c] == currentValue && newRow - 1 != lastMergedRow) {
                            board[newRow - 1][c] += currentValue;
                            score += currentValue + currentValue;
                            lastMergedRow = newRow - 1; // Mark this row as merged
                            newRow--;
                            moved = true;
                        } else if (newRow < 4) {
                            board[newRow][c] = currentValue;
                            moved |= newRow != r; // Move occurred
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = 4; // To ensure one merge per column
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0; // Clear current position

                        // Move as far down as possible
                        int newRow = Math.min(3, findFirstZeroBelow(r, c));

                        // Check for merge
                        if (newRow < 3 && board[newRow + 1][c] == currentValue && newRow + 1 != lastMergedRow) {
                            board[newRow + 1][c] += currentValue;
                            score += currentValue + currentValue;
                            lastMergedRow = newRow + 1; // Mark this row as merged
                            newRow++;
                            moved = true;
                        } else if (newRow >= 0) {
                            board[newRow][c] = currentValue;
                            moved |= newRow != r; // Move occurred
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1; // To ensure one merge per row
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0; // Clear current position

                        // Move as far left as possible
                        int newCol = Math.max(0, findFirstZeroLeft(r, c));

                        // Check for merge
                        if (newCol > 0 && board[r][newCol - 1] == currentValue && newCol - 1 != lastMergedCol) {
                            board[r][newCol - 1] += currentValue;
                            score += currentValue + currentValue;
                            lastMergedCol = newCol - 1; // Mark this column as merged
                            newCol--;
                            moved = true;
                        } else if (newCol < 4) {
                            board[r][newCol] = currentValue;
                            moved |= newCol != c; // Move occurred
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = 4; // To ensure one merge per row
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0; // Clear current position

                        // Move as far right as possible
                        int newCol = Math.min(3, findFirstZeroRight(r, c));

                        // Check for merge
                        if (newCol < 3 && board[r][newCol + 1] == currentValue && newCol + 1 != lastMergedCol) {
                            board[r][newCol + 1] += currentValue;
                            score += currentValue + currentValue;
                            lastMergedCol = newCol + 1; // Mark this column as merged
                            newCol++;
                            moved = true;
                        } else if (newCol >= 0) {
                            board[r][newCol] = currentValue;
                            moved |= newCol != c; // Move occurred
                        }
                    }
                }
            }
            return moved;
        }

        private int findFirstZeroAbove(int row, int col) {
            for (int r = row - 1; r >= 0; r--) {
                if (board[r][col] == 0) {
                    return r;
                }
            }
            return row;
        }

        private int findFirstZeroBelow(int row, int col) {
            for (int r = row + 1; r < 4; r++) {
                if (board[r][col] == 0) {
                    return r;
                }
            }
            return row;
        }

        private int findFirstZeroLeft(int row, int col) {
            for (int c = col - 1; c >= 0; c--) {
                if (board[row][c] == 0) {
                    return c;
                }
            }
            return col;
        }

        private int findFirstZeroRight(int row, int col) {
            for (int c = col + 1; c < 4; c++) {
                if (board[row][c] == 0) {
                    return c;
                }
            }
            return col;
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

        private void spawnTile() {
            if (!hasEmptyCells()) {
                return;
            }
            int[][] emptyPositions = new int[16][2];
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions[emptyCount][0] = r;
                        emptyPositions[emptyCount][1] = c;
                        emptyCount++;
                    }
                }
            }
            int index = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            board[emptyPositions[index][0]][emptyPositions[index][1]] = value;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}