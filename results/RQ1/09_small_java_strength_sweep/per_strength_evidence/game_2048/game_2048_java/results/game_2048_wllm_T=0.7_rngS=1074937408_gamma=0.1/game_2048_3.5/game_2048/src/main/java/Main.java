
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Thin entry point that constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            // Return a defensive deep copy of the board
            int[][] copiedBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copiedBoard[r], 0, 4);
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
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
            if (canMoveInDirection(Direction.UP) || canMoveInDirection(Direction.DOWN) ||
                canMoveInDirection(Direction.LEFT) || canMoveInDirection(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
            int[][] originalBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, originalBoard[r], 0, 4);
            }

            switch (dir) {
                case UP:
                    boardChanged = moveUp();
                    break;
                case DOWN:
                    boardChanged = moveDown();
                    break;
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    boardChanged = moveRight();
                    break;
            }

            if (boardChanged && spawnEnabled) {
                spawn();
            }

            for (int r = 0; r < 4; r++) {
                if (!Arrays.equals(originalBoard[r], board[r])) {
                    return true;
                }
            }
            return false;
        }

        public void reset() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            this.spawnEnabled = enablePostMoveSpawn;
            this.score = 0;
        }

        private void spawn() {
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (this.board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return; // No empty space to spawn
            }

            int spawnIndex = rng.nextInt(emptyCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCounter = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (this.board[r][c] == 0) {
                        if (emptyCounter == spawnIndex) {
                            this.board[r][c] = value;
                            return;
                        }
                        emptyCounter++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int mergeTarget = 0;
                int mergeTile = 0;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (mergeTile == 0) {
                            mergeTile = board[r][c];
                            board[r][c] = 0;
                        } else if (mergeTile == board[r][c]) {
                            board[mergeTarget][c] = mergeTile + board[r][c];
                            score += board[mergeTarget][c];
                            board[r][c] = 0;
                            mergeTile = 0;
                            mergeTarget++;
                            moved = true;
                        } else {
                            board[mergeTarget][c] = mergeTile;
                            mergeTile = board[r][c];
                            if (r != mergeTarget) {
                                board[r][c] = 0;
                                moved = true;
                            }
                            mergeTarget++;
                        }
                    }
                }
                if (mergeTile != 0) {
                    board[mergeTarget][c] = mergeTile;
                    if (mergeTarget != 3) {
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int mergeTarget = 3;
                int mergeTile = 0;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (mergeTile == 0) {
                            mergeTile = board[r][c];
                            board[r][c] = 0;
                        } else if (mergeTile == board[r][c]) {
                            board[mergeTarget][c] = mergeTile + board[r][c];
                            score += board[mergeTarget][c];
                            board[r][c] = 0;
                            mergeTile = 0;
                            mergeTarget--;
                            moved = true;
                        } else {
                            board[mergeTarget][c] = mergeTile;
                            mergeTile = board[r][c];
                            if (r != mergeTarget) {
                                board[r][c] = 0;
                                moved = true;
                            }
                            mergeTarget--;
                        }
                    }
                }
                if (mergeTile != 0) {
                    board[mergeTarget][c] = mergeTile;
                    if (mergeTarget != 0) {
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int mergeTarget = 0;
                int mergeTile = 0;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (mergeTile == 0) {
                            mergeTile = board[r][c];
                            board[r][c] = 0;
                        } else if (mergeTile == board[r][c]) {
                            board[r][mergeTarget] = mergeTile + board[r][c];
                            score += board[r][mergeTarget];
                            board[r][c] = 0;
                            mergeTile = 0;
                            mergeTarget++;
                            moved = true;
                        } else {
                            board[r][mergeTarget] = mergeTile;
                            mergeTile = board[r][c];
                            if (c != mergeTarget) {
                                board[r][c] = 0;
                                moved = true;
                            }
                            mergeTarget++;
                        }
                    }
                }
                if (mergeTile != 0) {
                    board[r][mergeTarget] = mergeTile;
                    if (mergeTarget != 3) {
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int mergeTarget = 3;
                int mergeTile = 0;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (mergeTile == 0) {
                            mergeTile = board[r][c];
                            board[r][c] = 0;
                        } else if (mergeTile == board[r][c]) {
                            board[r][mergeTarget] = mergeTile + board[r][c];
                            score += board[r][mergeTarget];
                            board[r][c] = 0;
                            mergeTile = 0;
                            mergeTarget--;
                            moved = true;
                        } else {
                            board[r][mergeTarget] = mergeTile;
                            mergeTile = board[r][c];
                            if (c != mergeTarget) {
                                board[r][c] = 0;
                                moved = true;
                            }
                            mergeTarget--;
                        }
                    }
                }
                if (mergeTile != 0) {
                    board[r][mergeTarget] = mergeTile;
                    if (mergeTarget != 0) {
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean canMoveInDirection(Direction dir) {
            switch (dir) {
                case UP:
                    return canMoveUp();
                case DOWN:
                    return canMoveDown();
                case LEFT:
                    return canMoveLeft();
                case RIGHT:
                    return canMoveRight();
                default:
                    return false;
            }
        }

        private boolean canMoveUp() {
            for (int r = 1; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int r = 2; r >= 0; r--) {
                for (int c = 0; c < 4; c++) {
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

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}