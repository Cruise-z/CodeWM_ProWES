
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Construct a new Game with default deterministic seed and return immediately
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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 || (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c])
                            || (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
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

        private boolean moveLine(int[] line) {
            int[] mergedLine = new int[BOARD_SIZE];
            int mergeIndex = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (line[i] != 0) {
                    if (mergeIndex > 0 && mergedLine[mergeIndex - 1] == line[i]) {
                        mergedLine[mergeIndex - 1] += line[i];
                        score += mergedLine[mergeIndex - 1];
                    } else {
                        mergedLine[mergeIndex++] = line[i];
                    }
                }
            }
            for (int i = mergeIndex; i < BOARD_SIZE; i++) {
                mergedLine[i] = 0;
            }
            return !Arrays.equals(line, mergedLine);
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[r][c];
                }
                changed |= moveLine(column);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = column[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[BOARD_SIZE - 1 - r] = board[r][c];
                }
                changed |= moveLine(column);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[BOARD_SIZE - 1 - r][c] = column[BOARD_SIZE - 1 - r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= moveLine(board[r]);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                for (int c = 0; c < BOARD_SIZE; c++) {
                    row[BOARD_SIZE - 1 - c] = board[r][c];
                }
                changed |= moveLine(row);
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][BOARD_SIZE - 1 - c] = row[BOARD_SIZE - 1 - c];
                }
            }
            return changed;
        }

        private void spawnTile() {
            List<Integer> emptyCells = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                Collections.shuffle(emptyCells, rng);
                int index = emptyCells.get(0);
                int value = (rng.nextInt(SPAWN_VALUE_FOUR_PROBABILITY) == 0) ? 4 : 2;
                board[index / BOARD_SIZE][index % BOARD_SIZE] = value;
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