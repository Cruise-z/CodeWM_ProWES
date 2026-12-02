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
            // Returns a defensive deep copy of the 4x4 board
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                copy[r] = Arrays.copyOf(board[r], 4);
            }
            return copy;
        }

        public int getScore() {
            // Returns the cumulative score
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible
            if (canMove(Direction.UP) || canMove(Direction.DOWN) ||
                canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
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

        public void reset() {
            // Resets to initial deterministic state
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean canMove(Direction dir) {
            int[][] tempBoard = getBoard();
            Game tempGame = new Game();
            tempGame.setBoardFixture(tempBoard, false);
            return tempGame.move(dir);
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[r][c];
                }
                int[] compressed = compress(column);
                changed |= !Arrays.equals(column, compressed);
                for (int r = 0; r < 4; r++) {
                    board[r][c] = compressed[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[3 - r][c];
                }
                int[] compressed = compress(column);
                changed |= !Arrays.equals(column, compressed);
                for (int r = 0; r < 4; r++) {
                    board[3 - r][c] = compressed[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = compress(board[r]);
                changed |= !Arrays.equals(row, board[r]);
                board[r] = row;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                for (int c = 0; c < 4; c++) {
                    row[c] = board[r][3 - c];
                }
                int[] compressed = compress(row);
                changed |= !Arrays.equals(row, compressed);
                for (int c = 0; c < 4; c++) {
                    board[r][3 - c] = compressed[c];
                }
            }
            return changed;
        }

        private int[] compress(int[] line) {
            int[] compressed = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (line[i] != 0) {
                    if (index > 0 && compressed[index - 1] == line[i]) {
                        compressed[index - 1] *= 2;
                        score += compressed[index - 1];
                    } else {
                        compressed[index++] = line[i];
                    }
                }
            }
            return compressed;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int countEmpty = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        countEmpty++;
                    }
                }
            }
            if (countEmpty == 0) {
                return;
            }
            int targetIndex = rng.nextInt(countEmpty);
            int currentIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == targetIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentIndex++;
                    }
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