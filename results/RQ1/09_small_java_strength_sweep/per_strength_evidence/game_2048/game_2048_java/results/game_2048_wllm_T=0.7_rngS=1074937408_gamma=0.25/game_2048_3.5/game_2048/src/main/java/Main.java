
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        // Headless entrypoint that constructs a Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int SPAWN_VALUE_FOUR_PROBABILITY = 10; // 1/10 chance for 4

        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public int[][] getBoard() {
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, boardCopy[r], 0, BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (getEmptyCells().size() > 0) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            int originalScore = score;
            boolean boardChanged = compressMoveAndMerge(dir);
            score += (score - originalScore);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean compressMoveAndMerge(Direction dir) {
            switch (dir) {
                case LEFT:
                    return processLines(true, true, false, false);
                case RIGHT:
                    return processLines(true, false, false, true);
                case UP:
                    return processLines(false, true, true, false);
                case DOWN:
                    return processLines(false, false, true, true);
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean processLines(boolean rowMajor, boolean reverseFirstPass, boolean reverseSecondPass, boolean reverseThirdPass) {
            boolean boardChanged = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                List<Integer> line = new ArrayList<>(BOARD_SIZE);
                for (int j = 0; j < BOARD_SIZE; j++) {
                    int value = (rowMajor ? board[i][j] : board[j][i]);
                    if (value != 0) {
                        line.add(value);
                    }
                }

                if (reverseFirstPass) {
                    Collections.reverse(line);
                }

                compressLine(line);

                if (reverseSecondPass) {
                    Collections.reverse(line);
                }

                mergeLine(line);

                if (reverseThirdPass) {
                    Collections.reverse(line);
                }

                while (line.size() < BOARD_SIZE) {
                    line.add(0);
                }

                for (int j = 0; j < BOARD_SIZE; j++) {
                    int newValue = (rowMajor ? line.get(j) : line.get(BOARD_SIZE - 1 - j));
                    if (newValue != (rowMajor ? board[i][j] : board[j][i])) {
                        boardChanged = true;
                    }
                    if (rowMajor) {
                        board[i][j] = newValue;
                    } else {
                        board[j][i] = newValue;
                    }
                }
            }
            return boardChanged;
        }

        private void compressLine(List<Integer> line) {
            for (int i = 0; i < line.size() - 1; i++) {
                if (line.get(i) == 0) {
                    line.remove(i);
                    line.add(0);
                }
            }
        }

        private void mergeLine(List<Integer> line) {
            for (int i = 0; i < line.size() - 1; i++) {
                if (line.get(i) == line.get(i + 1)) {
                    line.set(i, line.get(i) * 2);
                    line.remove(i + 1);
                    i--; // Stay on merged line index for potential further merges in this line
                }
            }
        }

        private void spawnTile() {
            List<Integer> emptyCells = getEmptyCells();
            if (!emptyCells.isEmpty()) {
                int idx = rng.nextInt(emptyCells.size());
                int emptyCellPos = emptyCells.get(idx);
                int row = emptyCellPos / BOARD_SIZE;
                int col = emptyCellPos % BOARD_SIZE;
                int value = (rng.nextInt(SPAWN_VALUE_FOUR_PROBABILITY) == 0) ? 4 : 2;
                board[row][col] = value;
            }
        }

        private List<Integer> getEmptyCells() {
            List<Integer> emptyCells = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            return emptyCells;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}