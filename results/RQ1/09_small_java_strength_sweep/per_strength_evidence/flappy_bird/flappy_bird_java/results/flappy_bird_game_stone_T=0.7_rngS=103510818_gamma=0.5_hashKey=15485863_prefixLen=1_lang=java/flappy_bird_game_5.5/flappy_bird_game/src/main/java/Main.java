import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
        // Demonstration sequence
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick
        game.tick(); // Second tick
        // End of demonstration
        game.reset();
    }

    public static class Game {
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private final List<Pipe> pipes = new ArrayList<>();
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            reset();
        }

        public void reset() {
            birdX = 5;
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
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        private void tickGravityMove() {
            vy += 1;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (pipeCollides(pipe)) {
                    gameOver = true;
                    break;
                }
            }
        }

        private boolean pipeCollides(Pipe pipe) {
            int birdTop = birdY;
            int birdBot = birdY + 0; // Since the problem statement assumes the bird occupies a single y-coordinate, we only consider birdY.
            int birdRight = birdX;
            int birdLeft = birdX;

            int pipeRight = pipe.x + PIPE_WIDTH - 1;
            int pipeBottom = pipe.gapStart - 1;
            int pipeTop = pipe.gapEnd + 1;

            // Horizontal inclusion
            boolean horizontalOverlap = birdRight >= pipe.x && birdLeft <= pipeRight;
            // Vertical inclusion
            boolean outsideGap = birdTop <= pipeBottom || birdBot >= pipeTop;

            return horizontalOverlap && outsideGap;
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH == birdX && !pipe.scored) {
                    pipe.scored = true;
                    score++;
                }
            }
        }

        public int getBirdX() {
            return birdX;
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
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            return pipes.size();
        }
    }

    public static class Pipe {
        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored;

        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}