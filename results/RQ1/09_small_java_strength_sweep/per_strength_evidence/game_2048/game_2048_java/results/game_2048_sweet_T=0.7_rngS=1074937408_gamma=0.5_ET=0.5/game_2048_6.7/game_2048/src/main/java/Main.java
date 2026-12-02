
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
            return performMove(Move::transpose, Move::slideAndMerge);
        }

        private boolean moveDown() {
            return performMove(
                b -> b,
                b -> reverseRows(new SlideAndMerge().perform(new int[][]{b[3], b[2], b[1], b[0]}))
            );
        }

        private boolean moveLeft() {
            return performMove(b -> b, Move::slideAndMerge);
        }

        private boolean moveRight() {
            return performMove(
                b -> reverseRows(new SlideAndMerge().perform(new int[][]{reverseRow(b[0]), reverseRow(b[1]), reverseRow(b[2]), reverseRow(b[3])})),
                b -> reverseRows(new SlideAndMerge().perform(new int[][]{b[3], b[2], b[1], b[0]}))
            );
        }

        private boolean performMove(Move transposeFunction, Move performMergeAction) {
            int[][] tempBoard = transposeFunction.apply(copyBoard(board));
            SlideAndMerge sliderMerger = new SlideAndMerge();
            sliderMerger.perform(tempBoard);
            if (!Arrays.deepEquals(board, tempBoard)) {
                board = transposeFunction.apply(tempBoard);
                if (spawnEnabled) {
                    spawnTile();
                }
                return true;
            }
            return false;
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
            Game clonedGame = new Game();
            clonedGame.board = copyBoard(this.board);
            clonedGame.move(dir);
            return !Arrays.deepEquals(board, clonedGame.board);
        }

        private void spawnTile() {
            if (!hasEmptyCells()) {
                return;
            }
            List<Integer> emptyPositions = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions.add(r * 4 + c);
                    }
                }
            }
            Collections.shuffle(emptyPositions, rng);
            int index = emptyPositions.get(0);
            int x = index / 4;
            int y = index % 4;
            board[x][y] = (rng.nextInt(10) == 0) ? 4 : 2;
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            return copiedBoard;
        }

        private int[][] transpose(int[][] board) {
            int[][] transposed = new int[4][4];
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    transposed[c][r] = board[r][c];
                }
            }
            return transposed;
        }

        private int[][] reverseRows(int[][] board) {
            return new int[][]{
                reverseRow(board[0]),
                reverseRow(board[1]),
                reverseRow(board[2]),
                reverseRow(board[3])
            };
        }

        private int[] reverseRow(int[] row) {
            return new int[]{row[3], row[2], row[1], row[0]};
        }
    }

    public static class Direction {
        public static final Direction UP = new Direction("UP");
        public static final Direction DOWN = new Direction("DOWN");
        public static final Direction LEFT = new Direction("LEFT");
        public static final Direction RIGHT = new Direction("RIGHT");

        private final String name;

        private Direction(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    interface Move {
        int[][] apply(int[][] board);
    }

    static class SlideAndMerge implements Move {
        @Override
        public int[][] perform(int[][] board) {
            for (int[] row : board) {
                slide(row);
                merge(row);
                slide(row);
            }
            return board;
        }

        private void slide(int[] row) {
            int lastZeroIndex = 0;
            for (int i = 0; i < 4; i++) {
                if (row[i] != 0) {
                    int temp = row[lastZeroIndex];
                    row[lastZeroIndex] = row[i];
                    row[i] = temp;
                    lastZeroIndex++;
                }
            }
        }

        private void merge(int[] row) {
            for (int i = 0; i < 3; i++) {
                if (row[i] == row[i + 1]) {
                    row[i] += row[i + 1];
                    row[i + 1] = 0;
                }
            }
        }
    }
}