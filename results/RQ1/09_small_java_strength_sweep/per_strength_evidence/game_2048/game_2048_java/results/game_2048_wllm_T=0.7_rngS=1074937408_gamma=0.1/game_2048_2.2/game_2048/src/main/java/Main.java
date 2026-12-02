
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
            int emptyCellsCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCellsCount++;
                    }
                }
            }

            if (emptyCellsCount == 0) {
                return; // No empty cells to spawn
            }

            int spawnIndex = rng.nextInt(emptyCellsCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;

            int count = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (count == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int mergeIndex = 0;
                int mergeValue = 0;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (mergeValue == 0) {
                            mergeValue = board[r][c];
                        } else if (board[r][c] == mergeValue) {
                            board[mergeIndex][c] = mergeValue * 2;
                            score += mergeValue * 2;
                            mergeValue = 0;
                            mergeIndex++;
                            changed = true;
                        } else {
                            board[mergeIndex][c] = mergeValue;
                            if (mergeIndex != r) {
                                changed = true;
                            }
                            mergeIndex++;
                            mergeValue = board[r][c];
                        }
                    }
                }
                if (mergeValue != 0) {
                    board[mergeIndex][c] = mergeValue;
                    if (mergeIndex != 3) {
                        changed = true;
                    }
                    mergeIndex++;
                }
                while (mergeIndex < 4) {
                    board[mergeIndex][c] = 0;
                    mergeIndex++;
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int mergeIndex = 3;
                int mergeValue = 0;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (mergeValue == 0) {
                            mergeValue = board[r][c];
                        } else if (board[r][c] == mergeValue) {
                            board[mergeIndex][c] = mergeValue * 2;
                            score += mergeValue * 2;
                            mergeValue = 0;
                            mergeIndex--;
                            changed = true;
                        } else {
                            board[mergeIndex][c] = mergeValue;
                            if (mergeIndex != r) {
                                changed = true;
                            }
                            mergeIndex--;
                            mergeValue = board[r][c];
                        }
                    }
                }
                if (mergeValue != 0) {
                    board[mergeIndex][c] = mergeValue;
                    if (mergeIndex != 0) {
                        changed = true;
                    }
                    mergeIndex--;
                }
                while (mergeIndex >= 0) {
                    board[mergeIndex][c] = 0;
                    mergeIndex--;
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int mergeIndex = 0;
                int mergeValue = 0;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (mergeValue == 0) {
                            mergeValue = board[r][c];
                        } else if (board[r][c] == mergeValue) {
                            board[r][mergeIndex] = mergeValue * 2;
                            score += mergeValue * 2;
                            mergeValue = 0;
                            mergeIndex++;
                            changed = true;
                        } else {
                            board[r][mergeIndex] = mergeValue;
                            if (mergeIndex != c) {
                                changed = true;
                            }
                            mergeIndex++;
                            mergeValue = board[r][c];
                        }
                    }
                }
                if (mergeValue != 0) {
                    board[r][mergeIndex] = mergeValue;
                    if (mergeIndex != 3) {
                        changed = true;
                    }
                    mergeIndex++;
                }
                while (mergeIndex < 4) {
                    board[r][mergeIndex] = 0;
                    mergeIndex++;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int mergeIndex = 3;
                int mergeValue = 0;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (mergeValue == 0) {
                            mergeValue = board[r][c];
                        } else if (board[r][c] == mergeValue) {
                            board[r][mergeIndex] = mergeValue * 2;
                            score += mergeValue * 2;
                            mergeValue = 0;
                            mergeIndex--;
                            changed = true;
                        } else {
                            board[r][mergeIndex] = mergeValue;
                            if (mergeIndex != c) {
                                changed = true;
                            }
                            mergeIndex--;
                            mergeValue = board[r][c];
                        }
                    }
                }
                if (mergeValue != 0) {
                    board[r][mergeIndex] = mergeValue;
                    if (mergeIndex != 0) {
                        changed = true;
                    }
                    mergeIndex--;
                }
                while (mergeIndex >= 0) {
                    board[r][mergeIndex] = 0;
                    mergeIndex--;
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