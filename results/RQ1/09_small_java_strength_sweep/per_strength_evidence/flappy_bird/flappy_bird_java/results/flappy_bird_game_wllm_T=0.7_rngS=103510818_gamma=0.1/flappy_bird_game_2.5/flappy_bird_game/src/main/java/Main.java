import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game object and run a tiny self-contained demonstration
        Game game = new Game();
        // Example demonstration: flap, tick, and print state
        game.flap();
        game.tick();
        System.out.println("Bird Y Position after flap and tick: " + game.getBirdY());
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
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
            if (!gameOver) {
                tickGravityMove();
                tickBirdMovement();
                tickPipesMovement();
                tickCollisionDetection();
                tickScoring();
            }
        }

        private void tickGravityMove() {
            vy += 1;
        }

        private void tickBirdMovement() {
            birdY += vy;
        }

        private void tickPipesMovement() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void tickCollisionDetection() {
            for (Pipe pipe : pipes) {
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH &&
                    !(birdY >= pipe.gapStart && birdY <= pipe.gapEnd)) {
                    gameOver = true;
                    break;
                }
            }
        }

        private void tickScoring() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH == birdX) {
                    score++;
                    pipe.scored = true;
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