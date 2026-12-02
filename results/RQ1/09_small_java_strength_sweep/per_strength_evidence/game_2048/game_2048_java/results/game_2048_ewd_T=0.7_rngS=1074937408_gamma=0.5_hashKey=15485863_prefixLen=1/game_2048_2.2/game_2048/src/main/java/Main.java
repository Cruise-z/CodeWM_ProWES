import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
        Game game = new Game();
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
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(board[i], 4);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (canMove()) {
                return false;
            }
            return true;
        }

        private boolean canMove() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0 ||
                        (i < 3 && board[i][j] == board[i + 1][j]) ||
                        (j < 3 && board[i][j] == board[i][j + 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean move(Direction dir) {
            int[][] oldBoard = copyBoard(board);
            switch (dir) {
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
            }
            boolean moved = !Arrays.deepEquals(oldBoard, board);
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(board[i], 4);
            }
            return copy;
        }

        private void moveUp() {
            for (int col = 0; col < 4; col++) {
                int[] line = new int[4];
                int index = 0;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        line[index++] = board[row][col];
                    }
                }
                for (int row = 0; row < 3; row++) {
                    if (line[row] == line[row + 1] && line[row] != 0) {
                        line[row] *= 2;
                        score += line[row];
                        line[++row] = 0;
                    }
                }
                index = 0;
                for (int row = 0; row < 4; row++) {
                    board[row][col] = line[index++];
                }
            }
        }

        private void moveDown() {
            for (int col = 0; col < 4; col++) {
                int[] line = new int[4];
                int index = 3;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        line[index--] = board[row][col];
                    }
                }
                for (int row = 3; row > 0; row--) {
                    if (line[row] == line[row - 1] && line[row] != 0) {
                        line[row] *= 2;
                        score += line[row];
                        line[--row] = 0;
                    }
                }
                index = 3;
                for (int row = 3; row >= 0; row--) {
                    board[row][col] = line[index--];
                }
            }
        }

        private void moveLeft() {
            for (int row = 0; row < 4; row++) {
                int[] line = new int[4];
                int index = 0;
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        line[index++] = board[row][col];
                    }
                }
                for (int col = 0; col < 3; col++) {
                    if (line[col] == line[col + 1] && line[col] != 0) {
                        line[col] *= 2;
                        score += line[col];
                        line[++col] = 0;
                    }
                }
                index = 0;
                for (int col = 0; col < 4; col++) {
                    board[row][col] = line[index++];
                }
            }
        }

        private void moveRight() {
            for (int row = 0; row < 4; row++) {
                int[] line = new int[4];
                int index = 3;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        line[index--] = board[row][col];
                    }
                }
                for (int col = 3; col > 0; col--) {
                    if (line[col] == line[col - 1] && line[col] != 0) {
                        line[col] *= 2;
                        score += line[col];
                        line[--col] = 0;
                    }
                }
                index = 3;
                for (int col = 3; col >= 0; col--) {
                    board[row][col] = line[index--];
                }
            }
        }

        private void spawn() {
            int emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0 && emptyCount == spawnIndex) {
                        board[i][j] = value;
                        return;
                    } else if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
        }

        public void reset() {
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng = new Random(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < 4; i++) {
                this.board[i] = Arrays.copyOf(board[i], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}