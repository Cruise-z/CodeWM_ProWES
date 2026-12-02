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
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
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
            // Returns true when no moves are possible.
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean changed = false;
            int[][] oldBoard = getBoard();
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
            return !areBoardsEqual(oldBoard, board);
        }

        public void reset() {
            // Resets to initial deterministic state.
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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
            int targetIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (currentIndex == targetIndex) {
                            board[i][j] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        int currentValue = board[row][col];
                        int targetRow = row;
                        while (targetRow > 0 && board[targetRow - 1][col] == 0) {
                            targetRow--;
                        }
                        if (targetRow > 0 && board[targetRow - 1][col] == currentValue && lastMergedRow != targetRow - 1) {
                            board[targetRow - 1][col] *= 2;
                            board[row][col] = 0;
                            score += board[targetRow - 1][col];
                            lastMergedRow = targetRow - 1;
                            changed = true;
                        } else if (targetRow != row) {
                            board[targetRow][col] = currentValue;
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        int currentValue = board[row][col];
                        int targetRow = row;
                        while (targetRow < 3 && board[targetRow + 1][col] == 0) {
                            targetRow++;
                        }
                        if (targetRow < 3 && board[targetRow + 1][col] == currentValue && lastMergedRow != targetRow + 1) {
                            board[targetRow + 1][col] *= 2;
                            board[row][col] = 0;
                            score += board[targetRow + 1][col];
                            lastMergedRow = targetRow + 1;
                            changed = true;
                        } else if (targetRow != row) {
                            board[targetRow][col] = currentValue;
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        int currentValue = board[row][col];
                        int targetCol = col;
                        while (targetCol > 0 && board[row][targetCol - 1] == 0) {
                            targetCol--;
                        }
                        if (targetCol > 0 && board[row][targetCol - 1] == currentValue && lastMergedCol != targetCol - 1) {
                            board[row][targetCol - 1] *= 2;
                            board[row][col] = 0;
                            score += board[row][targetCol - 1];
                            lastMergedCol = targetCol - 1;
                            changed = true;
                        } else if (targetCol != col) {
                            board[row][targetCol] = currentValue;
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        int currentValue = board[row][col];
                        int targetCol = col;
                        while (targetCol < 3 && board[row][targetCol + 1] == 0) {
                            targetCol++;
                        }
                        if (targetCol < 3 && board[row][targetCol + 1] == currentValue && lastMergedCol != targetCol + 1) {
                            board[row][targetCol + 1] *= 2;
                            board[row][col] = 0;
                            score += board[row][targetCol + 1];
                            lastMergedCol = targetCol + 1;
                            changed = true;
                        } else if (targetCol != col) {
                            board[row][targetCol] = currentValue;
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean canMove(Direction dir) {
            int[][] tempBoard = getBoard();
            Game tempGame = new Game();
            tempGame.setBoardFixture(tempBoard, false);
            return tempGame.move(dir);
        }

        private boolean areBoardsEqual(int[][] board1, int[][] board2) {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board1[i][j] != board2[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}