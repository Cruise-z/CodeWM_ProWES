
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
            if (canMoveInDirection(Direction.UP) || canMoveInDirection(Direction.DOWN) ||
                canMoveInDirection(Direction.LEFT) || canMoveInDirection(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            boolean changed = false;
            int[][] originalBoard = cloneBoard(board);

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

            return !Arrays.deepEquals(originalBoard, board);
        }

        public void reset() {
            // Resets to initial deterministic state
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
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
            // Spawns exactly one new tile deterministically
            int emptyCells = countEmptyCells();
            if (emptyCells == 0) {
                return;
            }
            int index = rng.nextInt(emptyCells);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (count == index) {
                            board[r][c] = value;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private int countEmptyCells() {
            int count = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int mergeIndex = 0;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (board[mergeIndex][col] == 0) {
                            board[mergeIndex][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[mergeIndex][col] == board[row][col]) {
                            board[mergeIndex][col] *= 2;
                            score += board[mergeIndex][col];
                            board[row][col] = 0;
                            mergeIndex++;
                            changed = true;
                        } else {
                            if (mergeIndex != row - 1) {
                                board[mergeIndex + 1][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            mergeIndex++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int mergeIndex = 3;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (board[mergeIndex][col] == 0) {
                            board[mergeIndex][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[mergeIndex][col] == board[row][col]) {
                            board[mergeIndex][col] *= 2;
                            score += board[mergeIndex][col];
                            board[row][col] = 0;
                            mergeIndex--;
                            changed = true;
                        } else {
                            if (mergeIndex != row + 1) {
                                board[mergeIndex - 1][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            mergeIndex--;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int mergeIndex = 0;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        if (board[row][mergeIndex] == 0) {
                            board[row][mergeIndex] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[row][mergeIndex] == board[row][col]) {
                            board[row][mergeIndex] *= 2;
                            score += board[row][mergeIndex];
                            board[row][col] = 0;
                            mergeIndex++;
                            changed = true;
                        } else {
                            if (mergeIndex != col - 1) {
                                board[row][mergeIndex + 1] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            mergeIndex++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int mergeIndex = 3;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (board[row][mergeIndex] == 0) {
                            board[row][mergeIndex] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[row][mergeIndex] == board[row][col]) {
                            board[row][mergeIndex] *= 2;
                            score += board[row][mergeIndex];
                            board[row][col] = 0;
                            mergeIndex--;
                            changed = true;
                        } else {
                            if (mergeIndex != col + 1) {
                                board[row][mergeIndex - 1] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            mergeIndex--;
                        }
                    }
                }
            }
            return changed;
        }

        private int[][] cloneBoard(int[][] original) {
            int[][] clone = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(original[i], 0, clone[i], 0, 4);
            }
            return clone;
        }

        private boolean canMoveInDirection(Direction dir) {
            int[][] tempBoard = cloneBoard(board);
            Game tempGame = new Game();
            tempGame.board = tempBoard;
            tempGame.spawnEnabled = false;
            return tempGame.move(dir);
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}