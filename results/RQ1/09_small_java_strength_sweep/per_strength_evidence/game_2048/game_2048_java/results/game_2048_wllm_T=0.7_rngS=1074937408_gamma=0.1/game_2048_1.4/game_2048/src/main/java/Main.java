
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint that constructs a new Game and returns immediately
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
            // Returns a defensive deep copy of the 4x4 board
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            return copiedBoard;
        }

        public int getScore() {
            // Returns the cumulative score
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            int[][] originalBoard = getBoard();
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

            return !Arrays.deepEquals(originalBoard, getBoard());
        }

        public void reset() {
            // Resets to initial deterministic state
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a tile at a random empty position
            int emptyCount = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        emptyCount++;
                    }
                }
            }

            if (emptyCount == 0) {
                return;
            }

            int index = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;

            int emptyIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (emptyIndex == index) {
                            board[r][c] = value;
                            return;
                        }
                        emptyIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                int index = 0;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        column[index++] = board[r][c];
                    }
                }

                for (int r = 0; r < 4; r++) {
                    board[r][c] = 0;
                }

                for (int r = 0; r < 3; r++) {
                    if (column[r] == column[r + 1] && column[r] != 0) {
                        column[r] += column[r + 1];
                        score += column[r];
                        column[r + 1] = 0;
                        r++;
                    }
                }

                index = 0;
                for (int r = 0; r < 4; r++) {
                    if (column[r] != 0) {
                        board[index++][c] = column[r];
                        if (index != r + 1) {
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                int index = 3;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        column[index--] = board[r][c];
                    }
                }

                for (int r = 0; r < 4; r++) {
                    board[r][c] = 0;
                }

                for (int r = 3; r > 0; r--) {
                    if (column[r] == column[r - 1] && column[r] != 0) {
                        column[r] += column[r - 1];
                        score += column[r];
                        column[r - 1] = 0;
                        r--;
                    }
                }

                index = 3;
                for (int r = 3; r >= 0; r--) {
                    if (column[r] != 0) {
                        board[index--][c] = column[r];
                        if (index != r - 1) {
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                int index = 0;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        row[index++] = board[r][c];
                    }
                }

                for (int c = 0; c < 4; c++) {
                    board[r][c] = 0;
                }

                for (int c = 0; c < 3; c++) {
                    if (row[c] == row[c + 1] && row[c] != 0) {
                        row[c] += row[c + 1];
                        score += row[c];
                        row[c + 1] = 0;
                        c++;
                    }
                }

                index = 0;
                for (int c = 0; c < 4; c++) {
                    if (row[c] != 0) {
                        board[r][index++] = row[c];
                        if (index != c + 1) {
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                int index = 3;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        row[index--] = board[r][c];
                    }
                }

                for (int c = 0; c < 4; c++) {
                    board[r][c] = 0;
                }

                for (int c = 3; c > 0; c--) {
                    if (row[c] == row[c - 1] && row[c] != 0) {
                        row[c] += row[c - 1];
                        score += row[c];
                        row[c - 1] = 0;
                        c--;
                    }
                }

                index = 3;
                for (int c = 3; c >= 0; c--) {
                    if (row[c] != 0) {
                        board[r][index--] = row[c];
                        if (index != c - 1) {
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean canMove(Direction dir) {
            // Checks if a move in the given direction is possible
            switch (dir) {
                case UP:
                    return canMoveUp();
                case DOWN:
                    return canMoveDown();
                case LEFT:
                    return canMoveLeft();
                case RIGHT:
                    return canMoveRight();
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int c = 0; c < 4; c++) {
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < 4; c++) {
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < 4; r++) {
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < 4; r++) {
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0 && (board[r][c + 1] == 0 || board[r][c + 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}