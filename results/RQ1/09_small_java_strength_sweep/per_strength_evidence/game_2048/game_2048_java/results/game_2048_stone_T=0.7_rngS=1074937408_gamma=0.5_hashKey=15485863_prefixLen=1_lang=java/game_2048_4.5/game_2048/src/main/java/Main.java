import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                copy[r] = Arrays.copyOf(board[r], 4);
            }
            return copy;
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
            if (hasZeroTile() || canMerge(Direction.UP) || canMerge(Direction.DOWN) || canMerge(Direction.LEFT) || canMerge(Direction.RIGHT)) {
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
                spawn();
            }
            return changed;
        }

        public void reset() {
            for (int r = 0; r < 4; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                this.board[r] = Arrays.copyOf(board[r], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int[] emptyTiles = new int[16];
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyTiles[emptyCount++] = r * 4 + c;
                    }
                }
            }
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int pos = emptyTiles[index];
                board[pos / 4][pos % 4] = value;
            }
        }

        private boolean hasZeroTile() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMerge(Direction dir) {
            switch (dir) {
                case UP:
                    for (int c = 0; c < 4; c++) {
                        for (int r = 0; r < 3; r++) {
                            if (board[r][c] != 0 && board[r + 1][c] == board[r][c]) {
                                return true;
                            }
                        }
                    }
                    break;
                case DOWN:
                    for (int c = 0; c < 4; c++) {
                        for (int r = 3; r > 0; r--) {
                            if (board[r][c] != 0 && board[r - 1][c] == board[r][c]) {
                                return true;
                            }
                        }
                    }
                    break;
                case LEFT:
                    for (int r = 0; r < 4; r++) {
                        for (int c = 0; c < 3; c++) {
                            if (board[r][c] != 0 && board[r][c + 1] == board[r][c]) {
                                return true;
                            }
                        }
                    }
                    break;
                case RIGHT:
                    for (int r = 0; r < 4; r++) {
                        for (int c = 3; c > 0; c--) {
                            if (board[r][c] != 0 && board[r][c - 1] == board[r][c]) {
                                return true;
                            }
                        }
                    }
                    break;
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedPos = -2;
                for (int r = 0; r < 3; r++) {
                    if (board[r][c] != 0) {
                        for (int r2 = r + 1; r2 < 4; r2++) {
                            if (board[r2][c] != 0) {
                                if (board[r2][c] == board[r][c] && lastMergedPos != r) {
                                    board[r][c] += board[r2][c];
                                    score += board[r][c];
                                    board[r2][c] = 0;
                                    lastMergedPos = r;
                                    r = r2 - 1;
                                    changed = true;
                                    break;
                                } else if (r2 != r + 1) {
                                    board[r + 1][c] = board[r2][c];
                                    board[r2][c] = 0;
                                    r = r2 - 1;
                                    changed = true;
                                    break;
                                }
                                break;
                            }
                        }
                    }
                }
                int lastNonZero = 0;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (r != lastNonZero) {
                            board[lastNonZero++][c] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        } else {
                            lastNonZero++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedPos = 6;
                for (int r = 3; r > 0; r--) {
                    if (board[r][c] != 0) {
                        for (int r2 = r - 1; r2 >= 0; r2--) {
                            if (board[r2][c] != 0) {
                                if (board[r2][c] == board[r][c] && lastMergedPos != r) {
                                    board[r][c] += board[r2][c];
                                    score += board[r][c];
                                    board[r2][c] = 0;
                                    lastMergedPos = r;
                                    r = r2 + 1;
                                    changed = true;
                                    break;
                                } else if (r2 != r - 1) {
                                    board[r - 1][c] = board[r2][c];
                                    board[r2][c] = 0;
                                    r = r2 + 1;
                                    changed = true;
                                    break;
                                }
                                break;
                            }
                        }
                    }
                }
                int lastNonZero = 3;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (r != lastNonZero) {
                            board[lastNonZero--][c] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        } else {
                            lastNonZero--;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedPos = -2;
                for (int c = 0; c < 3; c++) {
                    if (board[r][c] != 0) {
                        for (int c2 = c + 1; c2 < 4; c2++) {
                            if (board[r][c2] != 0) {
                                if (board[r][c2] == board[r][c] && lastMergedPos != c) {
                                    board[r][c] += board[r][c2];
                                    score += board[r][c];
                                    board[r][c2] = 0;
                                    lastMergedPos = c;
                                    c = c2 - 1;
                                    changed = true;
                                    break;
                                } else if (c2 != c + 1) {
                                    board[r][c + 1] = board[r][c2];
                                    board[r][c2] = 0;
                                    c = c2 - 1;
                                    changed = true;
                                    break;
                                }
                                break;
                            }
                        }
                    }
                }
                int lastNonZero = 0;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (c != lastNonZero) {
                            board[r][lastNonZero++] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        } else {
                            lastNonZero++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedPos = 6;
                for (int c = 3; c > 0; c--) {
                    if (board[r][c] != 0) {
                        for (int c2 = c - 1; c2 >= 0; c2--) {
                            if (board[r][c2] != 0) {
                                if (board[r][c2] == board[r][c] && lastMergedPos != c) {
                                    board[r][c] += board[r][c2];
                                    score += board[r][c];
                                    board[r][c2] = 0;
                                    lastMergedPos = c;
                                    c = c2 + 1;
                                    changed = true;
                                    break;
                                } else if (c2 != c - 1) {
                                    board[r][c - 1] = board[r][c2];
                                    board[r][c2] = 0;
                                    c = c2 + 1;
                                    changed = true;
                                    break;
                                }
                                break;
                            }
                        }
                    }
                }
                int lastNonZero = 3;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (c != lastNonZero) {
                            board[r][lastNonZero--] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        } else {
                            lastNonZero--;
                        }
                    }
                }
            }
            return changed;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}