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
                int currentScore = getScore();
                int pointsEarned = currentScore - prevScore;
                score += pointsEarned;
                if (spawnEnabled) {
                    spawnTile();
                }
            }

            return boardChanged;
        }

        public void reset() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            this.spawnEnabled = enablePostMoveSpawn;
            score = 0;
        }

        private void rotateClockwise() {
            int temp;
            for (int i = 0; i < 2; i++) {
                for (int j = i; j < 3 - i; j++) {
                    temp = board[i][j];

                    // move bottom left into top left
                    board[i][j] = board[3 - j][i];

                    // move bottom right into bottom left
                    board[3 - j][i] = board[3 - i][3 - j];

                    // move top right into bottom right
                    board[3 - i][3 - j] = board[j][3 - i];

                    // move top left into top right
                    board[j][3 - i] = temp;
                }
            }
        }

        private boolean slideAndMerge(boolean reverse) {
            boolean changed = false;

            for (int i = 0; i < 4; i++) {
                int[] row = new int[4];
                System.arraycopy(board[i], 0, row, 0, 4);
                if (reverse) {
                    reverseArray(row);
                }

                int[] newRow = new int[4];
                int position = 0;
                for (int j = 0; j < 3; j++) {
                    if (row[j] != 0) {
                        if (row[j] == row[j + 1]) {
                            newRow[position++] = row[j] * 2;
                            score += row[j] * 2;
                            j++;
                        } else {
                            newRow[position++] = row[j];
                        }
                    }
                }
                if (row[3] != 0) {
                    newRow[position] = row[3];
                }

                if (reverse) {
                    reverseArray(newRow);
                }

                if (!arrayEquals(row, newRow)) {
                    changed = true;
                    board[i] = newRow;
                }
            }

            return changed;
        }

        private void reverseArray(int[] arr) {
            for (int i = 0; i < arr.length / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[arr.length - 1 - i];
                arr[arr.length - 1 - i] = temp;
            }
        }

        private boolean arrayEquals(int[] arr1, int[] arr2) {
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i]) {
                    return false;
                }
            }
            return true;
        }

        private void spawnTile() {
            int emptyCellsCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCellsCount++;
                    }
                }
            }

            if (emptyCellsCount == 0) {
                return;
            }

            int index = rng.nextInt(emptyCellsCount);
            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (count == index) {
                            board[i][j] = rng.nextInt(10) == 0 ? 4 : 2;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private boolean hasTileValue(int value) {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == value) {
                        return true;
                    }
                }
            }
            return false;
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