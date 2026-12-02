
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Game with default deterministic seed and returns immediately.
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
            return copyBoard(board);
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int[] row : board) {
                for (int num : row) {
                    if (num >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (hasEmptyCells()) {
                return false;
            }
            return !canMoveInDirection(Direction.UP) && 
                   !canMoveInDirection(Direction.DOWN) && 
                   !canMoveInDirection(Direction.LEFT) && 
                   !canMoveInDirection(Direction.RIGHT);
        }

        public boolean move(Direction dir) {
            switch (dir) {
                case UP:
                    return moveUp();
                case DOWN:
                    return moveDown();
                case LEFT:
                    return moveLeft();
                case RIGHT:
                    return moveRight();
                default:
                    return false;
            }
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
            this.board = copyBoard(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            return performMove(Move::transpose).moveLeft().performMove(Move::transpose).isBoardChanged();
        }

        private boolean moveDown() {
            return performMove(Move::transpose).moveRight().performMove(Move::transpose).isBoardChanged();
        }

        private boolean moveLeft() {
            return performMove(m -> moveLine(m, 0)).isBoardChanged();
        }

        private boolean moveRight() {
            return performMove(m -> moveLine(m, 3)).isBoardChanged();
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int num : row) {
                    if (num == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveInDirection(Direction dir) {
            Game tmp = new Game();
            tmp.setBoardFixture(copyBoard(this.board), false);
            return tmp.move(dir);
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copy[i], 0, 4);
            }
            return copy;
        }

        private void spawnTile() {
            List<Integer> emptyPositions = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions.add(r * 4 + c);
                    }
                }
            }
            if (!emptyPositions.isEmpty()) {
                Integer pos = emptyPositions.get(rng.nextInt(emptyPositions.size()));
                board[pos / 4][pos % 4] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }

        private boolean isBoardChanged(int[][] beforeMove) {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (beforeMove[r][c] != board[r][c]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private interface Move {
            Game perform(Game g);
        }

        private Game performMove(Move action) {
            int[][] beforeMove = copyBoard(board);
            action.perform(this);
            if (spawnEnabled && isBoardChanged(beforeMove)) {
                spawnTile();
            }
            return this;
        }

        private Game moveLine(List<Integer> line, int directionIndex) {
            List<Integer> nonZeroValues = new ArrayList<>();
            for (int num : line) {
                if (num != 0) {
                    nonZeroValues.add(num);
                }
            }
            List<Integer> mergedLine = new ArrayList<>(Collections.nCopies(4, 0));
            for (int i = 0; i < nonZeroValues.size(); i++) {
                if (i + 1 < nonZeroValues.size() && nonZeroValues.get(i).equals(nonZeroValues.get(i + 1))) {
                    int sum = nonZeroValues.get(i) + nonZeroValues.get(i + 1);
                    mergedLine.set(directionIndex, sum);
                    score += sum;
                    directionIndex += (directionIndex < 2) ? 1 : -1;
                    i++;
                } else {
                    mergedLine.set(directionIndex, nonZeroValues.get(i));
                    directionIndex += (directionIndex < 2) ? 1 : -1;
                }
            }
            for (int r = 0; r < 4; r++) {
                if (line.equals(Arrays.asList(board[r]))) {
                    for (int c = 0; c < 4; c++) {
                        board[r][c] = mergedLine.get(c);
                    }
                }
            }
            return this;
        }

        private static List<Integer> transpose(List<Integer> line) {
            List<Integer> transposed = new ArrayList<>(Collections.nCopies(4, 0));
            for (int i = 0; i < 4; i++) {
                transposed.set(i, line.get((i % 4) * 4 + (i / 4)));
            }
            return transposed;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}