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
            return score;
        }

        public boolean isWon() {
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
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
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
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int emptyCells = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCells);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (count == spawnIndex) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private boolean canMove(Direction dir) {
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

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 0; row < 3; row++) {
                    if (board[row][col] != 0) {
                        for (int targetRow = row + 1; targetRow < 4; targetRow++) {
                            if (board[targetRow][col] == 0) {
                                board[targetRow][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            } else if (board[targetRow][col] == board[row][col]) {
                                if (targetRow != lastMergedRow) {
                                    board[targetRow][col] += board[row][col];
                                    score += board[targetRow][col];
                                    board[row][col] = 0;
                                    changed = true;
                                    lastMergedRow = targetRow;
                                }
                                break;
                            } else {
                                break;
                            }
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
                for (int row = 3; row > 0; row--) {
                    if (board[row][col] != 0) {
                        for (int targetRow = row - 1; targetRow >= 0; targetRow--) {
                            if (board[targetRow][col] == 0) {
                                board[targetRow][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            } else if (board[targetRow][col] == board[row][col]) {
                                if (targetRow != lastMergedRow) {
                                    board[targetRow][col] += board[row][col];
                                    score += board[targetRow][col];
                                    board[row][col] = 0;
                                    changed = true;
                                    lastMergedRow = targetRow;
                                }
                                break;
                            } else {
                                break;
                            }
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
                for (int col = 0; col < 3; col++) {
                    if (board[row][col] != 0) {
                        for (int targetCol = col + 1; targetCol < 4; targetCol++) {
                            if (board[row][targetCol] == 0) {
                                board[row][targetCol] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            } else if (board[row][targetCol] == board[row][col]) {
                                if (targetCol != lastMergedCol) {
                                    board[row][targetCol] += board[row][col];
                                    score += board[row][targetCol];
                                    board[row][col] = 0;
                                    changed = true;
                                    lastMergedCol = targetCol;
                                }
                                break;
                            } else {
                                break;
                            }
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
                for (int col = 3; col > 0; col--) {
                    if (board[row][col] != 0) {
                        for (int targetCol = col - 1; targetCol >= 0; targetCol--) {
                            if (board[row][targetCol] == 0) {
                                board[row][targetCol] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            } else if (board[row][targetCol] == board[row][col]) {
                                if (targetCol != lastMergedCol) {
                                    board[row][targetCol] += board[row][col];
                                    score += board[row][targetCol];
                                    board[row][col] = 0;
                                    changed = true;
                                    lastMergedCol = targetCol;
                                }
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean canMoveUp() {
            for (int col = 0; col < 4; col++) {
                for (int row = 0; row < 3; row++) {
                    if (board[row][col] != 0) {
                        for (int targetRow = row + 1; targetRow < 4; targetRow++) {
                            if (board[targetRow][col] == 0 || board[targetRow][col] == board[row][col]) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int col = 0; col < 4; col++) {
                for (int row = 3; row > 0; row--) {
                    if (board[row][col] != 0) {
                        for (int targetRow = row - 1; targetRow >= 0; targetRow--) {
                            if (board[targetRow][col] == 0 || board[targetRow][col] == board[row][col]) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 3; col++) {
                    if (board[row][col] != 0) {
                        for (int targetCol = col + 1; targetCol < 4; targetCol++) {
                            if (board[row][targetCol] == 0 || board[row][targetCol] == board[row][col]) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int row = 0; row < 4; row++) {
                for (int col = 3; col > 0; col--) {
                    if (board[row][col] != 0) {
                        for (int targetCol = col - 1; targetCol >= 0; targetCol--) {
                            if (board[row][targetCol] == 0 || board[row][targetCol] == board[row][col]) {
                                return true;
                            }
                        }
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