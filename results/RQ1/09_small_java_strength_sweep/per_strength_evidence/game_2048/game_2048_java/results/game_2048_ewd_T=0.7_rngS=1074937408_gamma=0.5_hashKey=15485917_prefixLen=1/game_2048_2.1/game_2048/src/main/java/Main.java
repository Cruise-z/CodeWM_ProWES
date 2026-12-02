import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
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
            if (hasEmptyCell()) {
                return false;
            }
            return !canMove(Direction.UP) && !canMove(Direction.DOWN) &&
                   !canMove(Direction.LEFT) && !canMove(Direction.RIGHT);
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
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int[] cell = emptyCells.get(rng.nextInt(emptyCells.size()));
                board[cell[0]][cell[1]] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }

        private boolean hasEmptyCell() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMove(Direction dir) {
            switch (dir) {
                case UP:
                    return canMoveUp();
                case DOWN:
                    return canMoveDown();
                case LEFT:
                    return canMoveLeft();
                case RIGHT:
                    return canMoveRight();
            }
            return false;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowUp(c, r, lastMergedRow);
                        if (targetRow != r) {
                            moved = true;
                            if (targetRow >= 0 && board[targetRow][c] == board[r][c]) {
                                board[targetRow][c] *= 2;
                                score += board[targetRow][c];
                                board[r][c] = 0;
                                lastMergedRow = targetRow;
                            } else {
                                if (targetRow == -1) {
                                    board[0][c] = board[r][c];
                                } else {
                                    board[targetRow + 1][c] = board[r][c];
                                }
                                board[r][c] = 0;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowDown(c, r, lastMergedRow);
                        if (targetRow != r) {
                            moved = true;
                            if (targetRow <= 3 && board[targetRow][c] == board[r][c]) {
                                board[targetRow][c] *= 2;
                                score += board[targetRow][c];
                                board[r][c] = 0;
                                lastMergedRow = targetRow;
                            } else {
                                if (targetRow == -1) {
                                    board[3][c] = board[r][c];
                                } else {
                                    board[targetRow - 1][c] = board[r][c];
                                }
                                board[r][c] = 0;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColLeft(r, c, lastMergedCol);
                        if (targetCol != c) {
                            moved = true;
                            if (targetCol >= 0 && board[r][targetCol] == board[r][c]) {
                                board[r][targetCol] *= 2;
                                score += board[r][targetCol];
                                board[r][c] = 0;
                                lastMergedCol = targetCol;
                            } else {
                                if (targetCol == -1) {
                                    board[r][0] = board[r][c];
                                } else {
                                    board[r][targetCol + 1] = board[r][c];
                                }
                                board[r][c] = 0;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColRight(r, c, lastMergedCol);
                        if (targetCol != c) {
                            moved = true;
                            if (targetCol <= 3 && board[r][targetCol] == board[r][c]) {
                                board[r][targetCol] *= 2;
                                score += board[r][targetCol];
                                board[r][c] = 0;
                                lastMergedCol = targetCol;
                            } else {
                                if (targetCol == -1) {
                                    board[r][3] = board[r][c];
                                } else {
                                    board[r][targetCol - 1] = board[r][c];
                                }
                                board[r][c] = 0;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private int findTargetRowUp(int col, int startRow, int lastMergedRow) {
            for (int r = 0; r < startRow; r++) {
                if (board[r][col] != 0) {
                    if (r != lastMergedRow && board[r][col] == board[startRow][col]) {
                        return r;
                    }
                    return -1;
                }
            }
            return 0;
        }

        private int findTargetRowDown(int col, int startRow, int lastMergedRow) {
            for (int r = 3; r > startRow; r--) {
                if (board[r][col] != 0) {
                    if (r != lastMergedRow && board[r][col] == board[startRow][col]) {
                        return r;
                    }
                    return -1;
                }
            }
            return 3;
        }

        private int findTargetColLeft(int row, int startCol, int lastMergedCol) {
            for (int c = 0; c < startCol; c++) {
                if (board[row][c] != 0) {
                    if (c != lastMergedCol && board[row][c] == board[row][startCol]) {
                        return c;
                    }
                    return -1;
                }
            }
            return 0;
        }

        private int findTargetColRight(int row, int startCol, int lastMergedCol) {
            for (int c = 3; c > startCol; c--) {
                if (board[row][c] != 0) {
                    if (c != lastMergedCol && board[row][c] == board[row][startCol]) {
                        return c;
                    }
                    return -1;
                }
            }
            return 3;
        }

        private boolean canMoveUp() {
            for (int c = 0; c < 4; c++) {
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < 4; c++) {
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < 4; r++) {
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < 4; r++) {
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0 && (board[r][c + 1] == 0 || board[r][c + 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}