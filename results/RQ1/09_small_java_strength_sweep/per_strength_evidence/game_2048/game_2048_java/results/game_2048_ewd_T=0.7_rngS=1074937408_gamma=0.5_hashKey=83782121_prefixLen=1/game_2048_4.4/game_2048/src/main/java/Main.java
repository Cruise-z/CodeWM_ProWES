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
        private int score;
        private boolean spawnEnabled;

        public Game() {
            rng = new Random(123456789L);
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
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
            boolean[][] alreadyMerged = new boolean[BOARD_SIZE][BOARD_SIZE];

            for (int i = 0; i < BOARD_SIZE; ++i) {
                for (int j = 0; j < BOARD_SIZE; ++j) {
                    int[] target = nextTarget(i, j, dir, alreadyMerged);
                    if (target != null) {
                        changed |= moveTile(i, j, target);
                    }
                }
            }

            if (changed && spawnEnabled) {
                spawnSingleTile();
            }

            return changed;
        }

        public void reset() {
            for (int i = 0; i < BOARD_SIZE; ++i) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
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

        private boolean canMoveInDirection(Direction direction) {
            for (int i = 0; i < BOARD_SIZE; ++i) {
                for (int j = 0; j < BOARD_SIZE; ++j) {
                    int[] target = nextTarget(i, j, direction, null);
                    if (target != null) {
                        return true;
                    }
                }
            }
            return false;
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

        private boolean moveTile(int xFrom, int yFrom, int[] target) {
            if (board[xFrom][yFrom] > 0 && board[xFrom][yFrom] == board[target[0]][target[1]]) {
                // Merge tiles
                board[target[0]][target[1]] += board[xFrom][yFrom];
                score += board[xFrom][yFrom] + board[xFrom][yFrom];
                board[xFrom][yFrom] = 0;
                return true;
            } else {
                // Just move
                if (board[xFrom][yFrom] > 0 && board[target[0]][target[1]] == 0) {
                    board[target[0]][target[1]] = board[xFrom][yFrom];
                    board[xFrom][yFrom] = 0;
                    return true;
                }
            }
            return false;
        }

        private int[] nextTarget(int xFrom, int yFrom, Direction dir, boolean[][] alreadyMerged) {
            if (board[xFrom][yFrom] == 0) {
                return null;
            }

            if (dir.getId() == Direction.UP.getId()) {
                for (int i = xFrom - 1; i >= 0; --i) {
                    if (board[xFrom][yFrom] > 0 && board[xFrom][yFrom] == board[i][yFrom] && alreadyMerged[i][yFrom] == false) {
                        return new int[] { i, yFrom };
                    } else if (board[xFrom][yFrom] > 0 && board[i][yFrom] == 0) {
                        return new int[] { i, yFrom };
                    } else {
                        return null;
                    }
                }
            } else if (dir.getId() == Direction.DOWN.getId()) {
                for (int i = xFrom + 1; i < BOARD_SIZE; ++i) {
                    if (board[xFrom][yFrom] > 0 && board[xFrom][yFrom] == board[i][yFrom] && alreadyMerged[i][yFrom] == false) {
                        return new int[] { i, yFrom };
                    } else if (board[xFrom][yFrom] > 0 && board[i][yFrom] == 0) {
                        return new int[] { i, yFrom };
                    } else {
                        return null;
                    }
                }
            } else if (dir.getId() == Direction.LEFT.getId()) {
                for (int i = yFrom - 1; i >= 0; --i) {
                    if (board[xFrom][yFrom] > 0 && board[xFrom][yFrom] == board[xFrom][i] && alreadyMerged[xFrom][i] == false) {
                        return new int[] { xFrom, i };
                    } else if (board[xFrom][yFrom] > 0 && board[xFrom][i] == 0) {
                        return new int[] { xFrom, i };
                    } else {
                        return null;
                    }
                }
            } else if (dir.getId() == Direction.RIGHT.getId()) {
                for (int i = yFrom + 1; i < BOARD_SIZE; ++i) {
                    if (board[xFrom][yFrom] > 0 && board[xFrom][yFrom] == board[xFrom][i] && alreadyMerged[xFrom][i] == false) {
                        return new int[] { xFrom, i };
                    } else if (board[xFrom][yFrom] > 0 && board[xFrom][i] == 0) {
                        return new int[] { xFrom, i };
                    } else {
                        return null;
                    }
                }
            }

            return null;
        }

        private void spawnTwoTiles() {
            spawnSingleTile();
            spawnSingleTile();
        }

        private void spawnSingleTile() {
            if (!anyEmptyCells()) {
                return;
            }

            int value = rng.nextInt(10) == 0 ? 4 : 2;
            boolean tileSpawned = false;
            while (!tileSpawned) {
                int randomX = rng.nextInt(BOARD_SIZE);
                int randomY = rng.nextInt(BOARD_SIZE);

                if (board[randomX][randomY] == 0) {
                    board[randomX][randomY] = value;
                    tileSpawned = true;
                }
            }
        }
    }


    public static void main(String[] args) {
        new Game();
    }
}