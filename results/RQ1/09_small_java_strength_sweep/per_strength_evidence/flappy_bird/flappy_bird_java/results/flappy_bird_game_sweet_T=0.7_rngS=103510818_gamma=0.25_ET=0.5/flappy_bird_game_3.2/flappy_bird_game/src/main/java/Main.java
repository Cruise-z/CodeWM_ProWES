import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game object and run a small self-contained demonstration
        Game game = new Game();
        // Example demonstration: one flap followed by one tick
        game.flap();
        game.tick();
        // Output some values for demonstration
        System.out.println("After flap and tick: vy = " + game.getVy() + ", birdY = " + game.getBirdY());
    }

    public static class Game {
        private static final int BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;
        private static final int INITIAL_SCORE = 0;
        private static final int GRAVITY = 1;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private final List<Pipe> pipes;

        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.birdY = INITIAL_BIRD_Y;
            this.vy = INITIAL_VY;
            this.score = INITIAL_SCORE;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            this.vy = -5;
        }

        public void tick() {
            tickGravityMove();
            movePipes();
            checkCollision();
            updateScore();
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
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            return pipes.size();
        }

        private void tickGravityMove() {
            this.vy += GRAVITY;
            this.birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap
                if (pipe.x <= BIRD_X && BIRD_X <= pipe.x + PIPE_WIDTH - 1) {
                    // Check vertical overlap
                    if (!(pipe.gapStart <= birdY && birdY <= pipe.gapEnd)) {
                        gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            if (!gameOver) {
                for (Pipe pipe : pipes) {
                    if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 < BIRD_X) {
                        pipe.scored = true;
                        score++;
                    }
                }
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
}