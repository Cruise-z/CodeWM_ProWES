
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct and demonstrate a Game instance
        Game game = new Game();
        
        // Example demo ticks
        game.tick();
        game.tick();
        
        // Example demo getters
        System.out.println("Bird Y: " + game.getBirdY());
        System.out.println("Score: " + game.getScore());
        System.out.println("Game Over: " + game.isGameOver());
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private static final int INITIAL_BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_GAME_OVER = false;
        private static final int GRAVITY = 1;
        private static final int PIPE_WIDTH = 2;
        private static final int PIPE_SPEED = 1;

        public Game() {
            reset();
        }

        public void reset() {
            birdX = INITIAL_BIRD_X;
            birdY = INITIAL_BIRD_Y;
            vy = INITIAL_VY;
            score = INITIAL_SCORE;
            gameOver = INITIAL_GAME_OVER;
            pipes.clear();
        }

        public void flap() {
            vy = -5;
        }

        public void tick() {
            applyGravityAndMove();
            applyMovementAndCheckCollision();
            applyScoring();
        }

        private void applyGravityAndMove() {
            vy += GRAVITY;
            birdY += vy;
            for (Pipe pipe : pipes) {
                pipe.x -= PIPE_SPEED;
            }
        }

        private void applyMovementAndCheckCollision() {
            for (Pipe pipe : pipes) {
                if (overlapWithBird(pipe) && !safeGap(pipe)) {
                    gameOver = true;
                }
            }
        }

        private void applyScoring() {
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH == birdX && !pipe.scored) {
                    pipe.scored = true;
                    score++;
                }
            }
        }

        private boolean overlapWithBird(Pipe pipe) {
            return birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH;
        }

        private boolean safeGap(Pipe pipe) {
            return birdY >= pipe.gapStart && birdY <= pipe.gapEnd;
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