import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private final long DEFAULT_SEED = 123456789L;
        private final Random rng = new Random(DEFAULT_SEED);
        private final int[][] board = new int[BOARD_SIZE][BOARD_SIZE];
        private int score;
        private boolean spawnEnabled;

        public Game() {
            reset();
        }

        public int[][] getBoard() {
            // Return a deep copy of the board
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (!canMove()) {
                return true;
            }
            return false;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = performMove(dir);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<int[]> emptyTiles = new ArrayList<>();
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyTiles.add(new int[]{i, j});
                    }
                }
            }
            if (!emptyTiles.isEmpty()) {
                int index = rng.nextInt(emptyTiles.size());
                int value = rng.nextInt(10) == 0 ? 4 : 2;
                int[] pos = emptyTiles.get(index);
                board[pos[0]][pos[1]] = value;
            }
        }

        private boolean canMove() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                    if (i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j]) {
                        return true;
                    }
                    if (j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean performMove(Direction dir) {
            boolean boardChanged = false;
            switch (dir) {
                case UP:
                    boardChanged |= moveUp();
                    break;
                case DOWN:
                    boardChanged |= moveDown();
                    break;
                case LEFT:
                    boardChanged |= moveLeft();
                    break;
                case RIGHT:
                    boardChanged |= moveRight();
                    break;
            }
            return boardChanged;
        }

        private boolean moveUp() {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRowWithTile = 0;
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (board[row][col] == 0) continue;

                    if (board[lastRowWithTile][col] == 0) {
                        board[lastRowWithTile][col] = board[row][col];
                        board[row][col] = 0;
                        boardChanged = true;
                    } else if (board[lastRowWithTile][col] == board[row][col]) {
                        board[lastRowWithTile][col] *= 2;
                        board[row][col] = 0;
                        score += board[lastRowWithTile][col];
                        boardChanged = true;
                        lastRowWithTile++;
                    } else {
                        lastRowWithTile++;
                        if (lastRowWithTile != row) {
                            board[lastRowWithTile][col] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveDown() {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRowWithTile = BOARD_SIZE - 1;
                for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                    if (board[row][col] == 0) continue;

                    if (board[lastRowWithTile][col] == 0) {
                        board[lastRowWithTile][col] = board[row][col];
                        board[row][col] = 0;
                        boardChanged = true;
                    } else if (board[lastRowWithTile][col] == board[row][col]) {
                        board[lastRowWithTile][col] *= 2;
                        board[row][col] = 0;
                        score += board[lastRowWithTile][col];
                        boardChanged = true;
                        lastRowWithTile--;
                    } else {
                        lastRowWithTile--;
                        if (lastRowWithTile != row) {
                            board[lastRowWithTile][col] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveLeft() {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastColWithTile = 0;
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) continue;

                    if (board[row][lastColWithTile] == 0) {
                        board[row][lastColWithTile] = board[row][col];
                        board[row][col] = 0;
                        boardChanged = true;
                    } else if (board[row][lastColWithTile] == board[row][col]) {
                        board[row][lastColWithTile] *= 2;
                        board[row][col] = 0;
                        score += board[row][lastColWithTile];
                        boardChanged = true;
                        lastColWithTile++;
                    } else {
                        lastColWithTile++;
                        if (lastColWithTile != col) {
                            board[row][lastColWithTile] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveRight() {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastColWithTile = BOARD_SIZE - 1;
                for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                    if (board[row][col] == 0) continue;

                    if (board[row][lastColWithTile] == 0) {
                        board[row][lastColWithTile] = board[row][col];
                        board[row][col] = 0;
                        boardChanged = true;
                    } else if (board[row][lastColWithTile] == board[row][col]) {
                        board[row][lastColWithTile] *= 2;
                        board[row][col] = 0;
                        score += board[row][lastColWithTile];
                        boardChanged = true;
                        lastColWithTile--;
                    } else {
                        lastColWithTile--;
                        if (lastColWithTile != col) {
                            board[row][lastColWithTile] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        }
                    }
                }
            }
            return boardChanged;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}