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
            if (hasZeroTile()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if ((i < 3 && board[i][j] == board[i + 1][j]) ||
                        (j < 3 && board[i][j] == board[i][j + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean moved = false;
            switch (dir) {
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
            }
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
        }

        public void reset() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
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

        private boolean hasZeroTile() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawn() {
            int[][] emptyPositions = new int[16][2];
            int emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyPositions[emptyCount++] = new int[]{i, j};
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            board[emptyPositions[spawnIndex][0]][emptyPositions[spawnIndex][1]] = spawnValue;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -2;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] == 0) {
                        continue;
                    }
                    int targetRow = row;
                    while (targetRow > 0 && board[targetRow - 1][col] == 0) {
                        targetRow--;
                    }
                    if (targetRow > 0 && board[targetRow - 1][col] == board[row][col] && targetRow - 1 != lastMergedRow) {
                        board[targetRow - 1][col] *= 2;
                        score += board[targetRow - 1][col];
                        board[row][col] = 0;
                        moved = true;
                        lastMergedRow = targetRow - 1;
                    } else if (targetRow != row) {
                        board[targetRow][col] = board[row][col];
                        board[row][col] = 0;
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -2;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] == 0) {
                        continue;
                    }
                    int targetRow = row;
                    while (targetRow < 3 && board[targetRow + 1][col] == 0) {
                        targetRow++;
                    }
                    if (targetRow < 3 && board[targetRow + 1][col] == board[row][col] && targetRow + 1 != lastMergedRow) {
                        board[targetRow + 1][col] *= 2;
                        score += board[targetRow + 1][col];
                        board[row][col] = 0;
                        moved = true;
                        lastMergedRow = targetRow + 1;
                    } else if (targetRow != row) {
                        board[targetRow][col] = board[row][col];
                        board[row][col] = 0;
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -2;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] == 0) {
                        continue;
                    }
                    int targetCol = col;
                    while (targetCol > 0 && board[row][targetCol - 1] == 0) {
                        targetCol--;
                    }
                    if (targetCol > 0 && board[row][targetCol - 1] == board[row][col] && targetCol - 1 != lastMergedCol) {
                        board[row][targetCol - 1] *= 2;
                        score += board[row][targetCol - 1];
                        board[row][col] = 0;
                        moved = true;
                        lastMergedCol = targetCol - 1;
                    } else if (targetCol != col) {
                        board[row][targetCol] = board[row][col];
                        board[row][col] = 0;
                        moved = true;
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -2;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] == 0) {
                        continue;
                    }
                    int targetCol = col;
                    while (targetCol < 3 && board[row][targetCol + 1] == 0) {
                        targetCol++;
                    }
                    if (targetCol < 3 && board[row][targetCol + 1] == board[row][col] && targetCol + 1 != lastMergedCol) {
                        board[row][targetCol + 1] *= 2;
                        score += board[row][targetCol + 1];
                        board[row][col] = 0;
                        moved = true;
                        lastMergedCol = targetCol + 1;
                    } else if (targetCol != col) {
                        board[row][targetCol] = board[row][col];
                        board[row][col] = 0;
                        moved = true;
                    }
                }
            }
            return moved;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}