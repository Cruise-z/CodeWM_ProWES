import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game object (ensuring its initial state), then demonstrate its lifecycle through deterministic method calls.
        Game game = new Game();
        
        // Example demo ticks
        game.tick();
        game.flap();
        game.tick();
        
        // Print bird position at the end of ticks
        System.out.println("Bird Position (X=" + game.getBirdX() + ", Y=" + game.getBirdY() + ")");
    }

    public static class Game {
        private final List<Pipe> pipes;
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.birdX = 5;
            this.birdY = 50;
            this.vy = 0;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            this.vy = -5;
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                tickBirdMovement();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        private void tickGravityMove() {
            this.vy += 1;
        }

        private void tickBirdMovement() {
            this.birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check collision horizontally (inclusive)
                if (pipe.x <= birdX && birdX <= pipe.x + PIPE_WIDTH - 1) {
                    // Check collision vertically (inclusive)
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Increase score if the leading edge of the pipe is equivalent to the birdX position and hasn't been scored yet.
                if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 == birdX) {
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
}