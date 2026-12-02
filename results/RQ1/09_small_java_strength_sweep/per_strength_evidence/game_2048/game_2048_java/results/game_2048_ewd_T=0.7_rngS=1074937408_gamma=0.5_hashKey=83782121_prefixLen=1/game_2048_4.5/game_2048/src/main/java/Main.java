import java.util.Arrays;
import java.util.Random;

class Main {

    public static class Direction {
        public static final Direction UP    = new Direction(1);
        public static final Direction DOWN  = new Direction(2);
        public static final Direction LEFT  = new Direction(3);
        public static final Direction RIGHT = new Direction(4);

        private final int id;

        private Direction(int id) {
            this.id = id;
        }

        public int getId() {
            return id;
        }
    }

    public static class Game {
        public static final int BOARD_SIZE = 4;

        private final Random rng;
        private final int[][] board;
        private boolean spawnEnabled;
        private int score;

        public Game() {
            rng = new Random(123456789L);
            board = new int[BOARD_SIZE][BOARD_SIZE];
            spawnEnabled = true;
            score = 0;
            spawnTwoTiles();
        }

        public int[][] getBoard() {
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < BOARD_SIZE; ++i) {
                for (int j = 0; j < BOARD_SIZE; ++j) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (anyEmptyCells()) {
                return false;
            }
            return !canMoveInDirection(Direction.UP) && 
                   !canMoveInDirection(Direction.DOWN) && 
                   !canMoveInDirection(Direction.LEFT) && 
                   !canMoveInDirection(Direction.RIGHT);
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            boolean[][] wasMerged = new boolean[BOARD_SIZE][BOARD_SIZE];

            if (dir.getId() == Direction.UP.getId()) {
                for (int col = 0; col < BOARD_SIZE; ++col) {
                    for (int row = 0; row < BOARD_SIZE - 1; ++row) {
                        if (board[row][col] > 0 && board[row+1][col] > 0 && board[row+1][col] == board[row][col] && !wasMerged[row+1][col]) {
                            board[row][col] += board[row+1][col];
                            score += board[row][col];
                            board[row+1][col] = 0;
                            wasMerged[row][col] = true;
                            changed = true;
                        } else {
                            int newRow = row;
                            while (newRow > 0 && board[newRow-1][col] == 0) {
                                newRow--;
                            }
                            if (newRow != row) {
                                board[newRow][col] = board[row][col];
                                board[row][col] = 0;
                                changed |= (newRow != row);
                            } else {
                                newRow++;
                                int temp = row;
                                while (newRow < BOARD_SIZE - 1 && board[newRow+1][col] > 0 && board[newRow+1][col] != board[row][col] && !wasMerged[temp][col]) {
                                    newRow++;
                                    if (board[newRow][col] > 0 && board[row][col] > 0 && board[row][col] == board[newRow][col]) {
                                        board[row][col] += board[newRow][col];
                                        score += board[row][col];
                                        board[newRow][col] = 0;
                                        wasMerged[temp][col] = true;
                                        changed |= (newRow != row);
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (dir.getId() == Direction.DOWN.getId()) {
                for (int col = 0; col < BOARD_SIZE; ++col) {
                    for (int row = BOARD_SIZE - 1; row > 0; --row) {
                        if (board[row][col] > 0 && board[row - 1][col] > 0 && board[row - 1][col] == board[row][col] && !wasMerged[row - 1][col]) {
                            board[row][col] += board[row - 1][col];
                            score += board[row][col];
                            board[row - 1][col] = 0;
                            wasMerged[row][col] = true;
                            changed = true;
                        } else {
                            int newRow = row;
                            while (newRow < BOARD_SIZE - 1 && board[newRow + 1][col] == 0) {
                                newRow++;
                            }
                            if (newRow != row) {
                                board[newRow][col] = board[row][col];
                                board[row][col] = 0;
                                changed |= (newRow != row);
                            } else {
                                newRow--;
                                int temp = row;
                                while (newRow > 0 && board[newRow - 1][col] > 0 && board[newRow - 1][col] != board[row][col] && !wasMerged[temp][col]) {
                                    newRow--;
                                    if (board[newRow][col] > 0 && board[row][col] > 0 && board[row][col] == board[newRow][col]) {
                                        board[row][col] += board[newRow][col];
                                        score += board[row][col];
                                        board[newRow][col] = 0;
                                        wasMerged[temp][col] = true;
                                        changed |= (newRow != row);
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (dir.getId() == Direction.LEFT.getId()) {
                for (int row = 0; row < BOARD_SIZE; ++row) {
                    for (int col = 0; col < BOARD_SIZE - 1; ++col) {
                        if (board[row][col] > 0 && board[row][col+1] > 0 && board[row][col+1] == board[row][col] && !wasMerged[row][col+1]) {
                            board[row][col] += board[row][col+1];
                            score += board[row][col];
                            board[row][col+1] = 0;
                            wasMerged[row][col] = true;
                            changed = true;
                        } else {
                            int newCol = col;
                            while (newCol > 0 && board[row][newCol-1] == 0) {
                                newCol--;
                            }
                            if (newCol != col) {
                                board[row][newCol] = board[row][col];
                                board[row][col] = 0;
                                changed |= (newCol != col);
                            } else {
                                newCol++;
                                int temp = col;
                                while (newCol < BOARD_SIZE - 1 && board[row][newCol+1] > 0 && board[row][newCol+1] != board[row][col] && !wasMerged[row][temp]) {
                                    newCol++;
                                    if (board[row][newCol] > 0 && board[row][col] > 0 && board[row][col] == board[row][newCol]) {
                                        board[row][col] += board[row][newCol];
                                        score += board[row][col];
                                        board[row][newCol] = 0;
                                        wasMerged[row][temp] = true;
                                        changed |= (newCol != col);
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (dir.getId() == Direction.RIGHT.getId()) {
                for (int row = 0; row < BOARD_SIZE; ++row) {
                    for (int col = BOARD_SIZE - 1; col > 0; --col) {
                        if (board[row][col] > 0 && board[row][col-1] > 0 && board[row][col-1] == board[row][col] && !wasMerged[row][col-1]) {
                            board[row][col] += board[row][col-1];
                            score += board[row][col];
                            board[row][col-1] = 0;
                            wasMerged[row][col] = true;
                            changed = true;
                        } else {
                            int newCol = col;
                            while (newCol < BOARD_SIZE - 1 && board[row][newCol+1] == 0) {
                                newCol++;
                            }
                            if (newCol != col) {
                                board[row][newCol] = board[row][col];
                                board[row][col] = 0;
                                changed |= (newCol != col);
                            } else {
                                newCol--;
                                int temp = col;
                                while (newCol > 0 && board[row][newCol-1] > 0 && board[row][newCol-1] != board[row][col] && !wasMerged[row][temp]) {
                                    newCol--;
                                    if (board[row][newCol] > 0 && board[row][col] > 0 && board[row][col] == board[row][newCol]) {
                                        board[row][col] += board[row][newCol];
                                        score += board[row][col];
                                        board[row][newCol] = 0;
                                        wasMerged[row][temp] = true;
                                        changed |= (newCol != col);
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (changed && spawnEnabled) {
                spawnNewTile();
            }
            return changed;
        }

        public void reset() {
            for (int i = 0; i < BOARD_SIZE; ++i) {
                for (int j = 0; j < BOARD_SIZE; ++j) {
                    board[i][j] = 0;
                }
            }
            score = 0;
            spawnEnabled = true;
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; ++i) {
                for (int j = 0; j < BOARD_SIZE; ++j) {
                    this.board[i][j] = board[i][j];
                }
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean anyEmptyCells() {
            for (int i = 0; i < BOARD_SIZE; ++i) {
                for (int j = 0; j < BOARD_SIZE; ++j) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveInDirection(Direction direction) {
            if (direction.getId() == Direction.UP.getId()) {
                for (int i = 1; i < BOARD_SIZE; ++i) {
                    for (int j = 0; j < BOARD_SIZE; ++j) {
                        if (board[i][j] > 0 && (board[i - 1][j] == board[i][j] || board[i - 1][j] == 0)) {
                            return true;
                        }
                    }
                }
            } else if (direction.getId() == Direction.DOWN.getId()) {
                for (int i = BOARD_SIZE - 1; i > 0; --i) {
                    for (int j = 0; j < BOARD_SIZE; ++j) {
                        if (board[i][j] > 0 && (board[i - 1][j] == board[i][j] || board[i - 1][j] == 0)) {
                            return true;
                        }
                    }
                }
            } else if (direction.getId() == Direction.LEFT.getId()) {
                for (int i = 0; i < BOARD_SIZE; ++i) {
                    for (int j = 1; j < BOARD_SIZE; ++j) {
                        if (board[i][j] > 0 && (board[i][j-1] == board[i][j] || board[i][j-1] == 0)) {
                            return true;
                        }
                    }
                }
            } else if (direction.getId() == Direction.RIGHT.getId()) {
                for (int i = 0; i < BOARD_SIZE; ++i) {
                    for (int j = BOARD_SIZE - 1; j > 0; --j) {
                        if (board[i][j] > 0 && (board[i][j-1] == board[i][j] || board[i][j-1] == 0)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private void spawnTwoTiles() {
            spawnNewTile();
            spawnNewTile();
        }

        private void spawnNewTile() {
            if (!anyEmptyCells()) {
                return;
            }
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            spawnSpecificValue(value);
        }

        private void spawnSpecificValue(int valueToSpawn) {
            if (!anyEmptyCells()) {
                return;
            }
            Random localRng = new Random(rng.nextLong());
            var emptyCells = getEmptyCells();
            if (!emptyCells.isEmpty()) {
                Point cell = emptyCells.get(localRng.nextInt(emptyCells.size()));
                board[cell.x()][cell.y()] = valueToSpawn;
            }
        }

        private List<Point> getEmptyCells() {
            List<Point> emptyCellsList = new ArrayList<>();
            for (int i = 0; i < BOARD_SIZE; ++i) {
                for (int j = 0; j < BOARD_SIZE; ++j) {
                    if (board[i][j] == 0) {
                        emptyCellsList.add(new Point(i, j));
                    }
                }
            }
            return emptyCellsList;
        }

        static class Point {
            private final int x;
            private final int y;
            
            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            int x() {
                return x;
            }

            int y() {
                return y;
            }
        }
    }

    public static void main(String[] args) {
        new Game();
    }
}