
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int SPAWN_VAL_PROB = 10; // 1/10 chance for value 4
        
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            init();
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
                    if (board[r][c] == 0 || (r + 1 < BOARD_SIZE && board[r][c] == board[r + 1][c]) 
                    		|| (c + 1 < BOARD_SIZE && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            switch (dir) {
                case UP:
                    return performMove();
                case DOWN:
                    rotateClockwise(2);
                    return performMove();
                case LEFT:
                    rotateClockwise(1);
                    return performMove();
                case RIGHT:
                    rotateClockwise(3);
                    return performMove();
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean performMove() {
            boolean moveMade = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                List<Integer> compressedRow = new ArrayList<>();
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        compressedRow.add(board[r][c]);
                    }
                }

                // Merge Tiles
                compressMerging(compressedRow);

                // Place back the tiles on the board
                Arrays.fill(board[r], 0);
                for (int idx = 0; idx < compressedRow.size(); idx++) {
                    board[r][idx] = compressedRow.get(idx);
                }

                // Check if any move was made on row.
                if(compressedRow.size() != 4){
                  moveMade = true;
                }
            }
            if (moveMade && spawnEnabled) {
                spawnTile();
            }
            return moveMade;
        }

        private void compressMerging(List<Integer> compressedRow) {
            for (int idx = 0; idx < compressedRow.size() - 1; idx++) {
                if (compressedRow.get(idx).equals(compressedRow.get(idx + 1))) {
                    compressedRow.set(idx, compressedRow.get(idx) * 2);
                    compressedRow.remove(idx + 1);
                    score += compressedRow.get(idx);
                }
            }
        }

        // Rotate 90 clockwise (right) based on count.
        private void rotateClockwise(int count) {
            for (; count > 0; count--) {
                int[][] boardTemp = new int[BOARD_SIZE][BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    for (int c = 0; c < BOARD_SIZE; c++) {
                        boardTemp[c][BOARD_SIZE - r - 1] = board[r][c];
                    }
                }
                this.board = boardTemp;
            }
        }

        public void reset() {
            init();
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        // Replace entire board
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void init() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng = new Random(DEFAULT_SEED);
        }

        private void spawnTile() {
            List<Integer> emptySlots = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptySlots.add(r * BOARD_SIZE + c);
                    }
                }
            }
            Integer randomIndex = emptySlots.get(rng.nextInt(emptySlots.size()));
            Integer randomNum = (rng.nextInt(SPAWN_VAL_PROB) == 0) ? 4 : 2;
            board[randomIndex / BOARD_SIZE][randomIndex % BOARD_SIZE] = randomNum;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}