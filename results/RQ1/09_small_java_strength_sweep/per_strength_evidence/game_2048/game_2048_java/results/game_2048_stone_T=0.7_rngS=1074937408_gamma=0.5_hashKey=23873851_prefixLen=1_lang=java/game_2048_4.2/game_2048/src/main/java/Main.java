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

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] newColumn = compressAndMerge(column);
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != newColumn[row]) {
                        changed = true;
                    }
                    board[row][col] = newColumn[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[3 - row][col];
                }
                int[] newColumn = compressAndMerge(column);
                for (int row = 0; row < 4; row++) {
                    if (board[3 - row][col] != newColumn[3 - row]) {
                        changed = true;
                    }
                    board[3 - row][col] = newColumn[3 - row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] newRow = compressAndMerge(board[row]);
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != newRow[col]) {
                        changed = true;
                    }
                    board[row][col] = newRow[col];
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] newRow = new int[4];
                for (int col = 0; col < 4; col++) {
                    newRow[col] = board[row][3 - col];
                }
                int[] compressedNewRow = compressAndMerge(newRow);
                for (int col = 0; col < 4; col++) {
                    if (board[row][3 - col] != compressedNewRow[3 - col]) {
                        changed = true;
                    }
                    board[row][3 - col] = compressedNewRow[3 - col];
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] arr) {
            int[] result = new int[4];
            int index = 0;
            for (int i = 0; i < 3; i++) {
                if (arr[i] != 0) {
                    if (arr[i] == arr[i + 1]) {
                        result[index++] = arr[i] * 2;
                        score += arr[i] * 2;
                        i++;
                    } else {
                        result[index++] = arr[i];
                    }
                }
            }
            if (index < 4 && arr[3] != 0) {
                result[index] = arr[3];
            }
            return result;
        }

        private void spawnTile() {
            int emptyCells = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCells);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;
            int currentIndex = 0;
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] == 0) {
                        if (currentIndex == spawnIndex) {
                            board[row][col] = spawnValue;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean canMove(Direction dir) {
            int[][] tempBoard = getBoard();
            Game tempGame = new Game();
            tempGame.setBoardFixture(tempBoard, false);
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