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
            return hasTileValue(2048);
        }

        public boolean isLost() {
            return !canMove(Direction.UP) && !canMove(Direction.DOWN) && !canMove(Direction.LEFT) && !canMove(Direction.RIGHT);
        }

        public boolean move(Direction dir) {
            int prevScore = score;
            boolean boardChanged = false;

            switch (dir) {
                case UP:
                    boardChanged = slideAndMerge(true);
                    break;
                case DOWN:
                    boardChanged = slideAndMerge(false);
                    break;
                case LEFT:
                    boardChanged = slideAndMerge(true);
                    rotateClockwise();
                    rotateClockwise();
                    rotateClockwise();
                    break;
                case RIGHT:
                    boardChanged = slideAndMerge(true);
                    rotateClockwise();
                    break;
            }

            if (boardChanged) {
                int currentScore = score - prevScore;
                if (spawnEnabled) {
                    spawnTile();
                }
            }

            return boardChanged;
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

        private boolean slideAndMerge(boolean reverse) {
            boolean changed = false;
            int step = reverse ? -1 : 1;
            int startIndex = reverse ? 3 : 0;
            int endIndex = reverse ? -1 : 4;

            for (int col = 0; col < 4; col++) {
                int lastMergedIndex = reverse ? (reverse ? 3 : 0) : (reverse ? -1 : 0);

                for (int row = startIndex; row != endIndex; row += step) {
                    if (board[row][col] == 0) continue;

                    int current = board[row][col];
                    board[row][col] = 0;

                    int nextRow = row + step;
                    while (nextRow >= 0 && nextRow < 4 && board[nextRow][col] == 0) {
                        nextRow += step;
                    }

                    if (nextRow >= 0 && nextRow < 4 && board[nextRow][col] == current && (lastMergedIndex != nextRow || reverse)) {
                        score += current * 2;
                        board[nextRow][col] *= 2;
                        changed = true;
                    } else {
                        if (row + step == nextRow) {
                            board[row][col] = current;
                        } else {
                            board[row + step - step][col] = current;
                            changed = true;
                        }
                    }

                    if (board[nextRow == -1 || nextRow == 4 ? row : nextRow][col] == current) {
                        lastMergedIndex = nextRow == -1 || nextRow == 4 ? row : nextRow;
                    }
                }
            }

            return changed;
        }

        private void rotateClockwise() {
            int temp;
            for (int i = 0; i < 2; i++) {
                for (int j = i; j < 3 - i; j++) {
                    temp = board[i][j];

                    board[i][j] = board[3 - j][i];
                    board[3 - j][i] = board[3 - i][3 - j];
                    board[3 - i][3 - j] = board[j][3 - i];
                    board[j][3 - i] = temp;
                }
            }
        }

        private void spawnTile() {
            int emptyCells = 0;
            for (int[] rows : board) {
                for (int cell : rows) {
                    if (cell == 0) {
                        emptyCells++;
                    }
                }
            }

            if (emptyCells == 0) return;

            int index = rng.nextInt(emptyCells);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;

            int count = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (count == index) {
                            board[r][c] = spawnValue;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private boolean hasTileValue(int value) {
            for (int[] rows : board) {
                for (int cell : rows) {
                    if (cell == value) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMove(Direction dir) {
            int temp = 0;
            Game clone = new Game();

            clone.copyState(this);

            if (clone.move(dir)) {
                return true;
            }

            return false;
        }

        private void copyState(Game other) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(other.board[r], 0, this.board[r], 0, 4);
            }
            this.spawnEnabled = other.spawnEnabled;
            this.score = other.score;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}