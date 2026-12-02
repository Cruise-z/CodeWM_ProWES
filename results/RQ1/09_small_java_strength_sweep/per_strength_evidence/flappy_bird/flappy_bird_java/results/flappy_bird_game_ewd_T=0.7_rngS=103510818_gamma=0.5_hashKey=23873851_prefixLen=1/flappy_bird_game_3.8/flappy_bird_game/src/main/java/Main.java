import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Starts and returns without reading input or opening a GUI.
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private final int BIRD_X = 5;
        private final int GRAVITY = 1;
        private final int SPEED = 1;
        private final int PIPE_WIDTH = 2;

        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        public Game() {
            reset();
        }

        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            vy = -5;
        }

        public void tick() {
            if (gameOver) {
                return;
            }

            tickGravityMove();
            moveBird();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        public int getBirdX() {
            return BIRD_X;
        }

        public int getBirdY() {
            return birdY;
        }

        public int getVy() {
            return vy;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            Pipe pipe = new Pipe();
            pipe.x = x;
            pipe.gapStart = gapStart;
            pipe.gapEnd = gapEnd;
            pipe.scored = false;
            pipes.add(pipe);
        }

        public int getPipeCount() {
            return pipes.size();
        }

        private void tickGravityMove() {
            vy += GRAVITY;
        }

        private void moveBird() {
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int pipeRightX = pipe.x + PIPE_WIDTH - 1;
                int pipeLeftX = pipe.x;

                boolean horizontalOverlap = (BIRD_X >= pipeLeftX && BIRD_X <= pipeRightX)
                    || (birdY == pipe.x);

                boolean verticalOverlap = birdY <= pipe.gapEnd && birdY >= pipe.gapStart;

                if (horizontalOverlap && !verticalOverlap) {
                    gameOver = true;
                    break;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int pipeRightX = pipe.x + PIPE_WIDTH - 1;
                int pipeLeftX = pipe.x;

                if (pipe.x < BIRD_X && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;
        }
    }
}