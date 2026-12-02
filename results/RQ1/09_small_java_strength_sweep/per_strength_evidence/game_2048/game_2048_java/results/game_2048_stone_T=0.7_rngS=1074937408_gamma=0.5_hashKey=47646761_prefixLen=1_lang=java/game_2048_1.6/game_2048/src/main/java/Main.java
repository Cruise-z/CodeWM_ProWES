import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.rng = new Random(DEFAULT_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            return Arrays.stream(board)
                         .map(int[]::clone)
                         .toArray(int[][]::new);
        }

        public int getScore() {
            return score;
        }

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

        public boolean isLost() {
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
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
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int targetIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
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
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = r;
                        for (int tr = r - 1; tr >= 0; tr--) {
                            if (board[tr][c] == 0) {
                                targetRow = tr;
                            } else if (board[tr][c] == board[r][c] && tr != lastMergedRow) {
                                targetRow = tr;
                                lastMergedRow = tr;
                                break;
                            } else {
                                break;
                            }
                        }
                        if (targetRow != r) {
                            changed = true;
                            if (targetRow == lastMergedRow) {
                                board[targetRow][c] *= 2;
                                score += board[targetRow][c];
                            } else {
                                board[targetRow][c] = board[r][c];
                            }
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = BOARD_SIZE;
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = r;
                        for (int tr = r + 1; tr < BOARD_SIZE; tr++) {
                            if (board[tr][c] == 0) {
                                targetRow = tr;
                            } else if (board[tr][c] == board[r][c] && tr != lastMergedRow) {
                                targetRow = tr;
                                lastMergedRow = tr;
                                break;
                            } else {
                                break;
                            }
                        }
                        if (targetRow != r) {
                            changed = true;
                            if (targetRow == lastMergedRow) {
                                board[targetRow][c] *= 2;
                                score += board[targetRow][c];
                            } else {
                                board[targetRow][c] = board[r][c];
                            }
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = c;
                        for (int tc = c - 1; tc >= 0; tc--) {
                            if (board[r][tc] == 0) {
                                targetCol = tc;
                            } else if (board[r][tc] == board[r][c] && tc != lastMergedCol) {
                                targetCol = tc;
                                lastMergedCol = tc;
                                break;
                            } else {
                                break;
                            }
                        }
                        if (targetCol != c) {
                            changed = true;
                            if (targetCol == lastMergedCol) {
                                board[r][targetCol] *= 2;
                                score += board[r][targetCol];
                            } else {
                                board[r][targetCol] = board[r][c];
                            }
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = BOARD_SIZE;
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = c;
                        for (int tc = c + 1; tc < BOARD_SIZE; tc++) {
                            if (board[r][tc] == 0) {
                                targetCol = tc;
                            } else if (board[r][tc] == board[r][c] && tc != lastMergedCol) {
                                targetCol = tc;
                                lastMergedCol = tc;
                                break;
                            } else {
                                break;
                            }
                        }
                        if (targetCol != c) {
                            changed = true;
                            if (targetCol == lastMergedCol) {
                                board[r][targetCol] *= 2;
                                score += board[r][targetCol];
                            } else {
                                board[r][targetCol] = board[r][c];
                            }
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean canMoveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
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