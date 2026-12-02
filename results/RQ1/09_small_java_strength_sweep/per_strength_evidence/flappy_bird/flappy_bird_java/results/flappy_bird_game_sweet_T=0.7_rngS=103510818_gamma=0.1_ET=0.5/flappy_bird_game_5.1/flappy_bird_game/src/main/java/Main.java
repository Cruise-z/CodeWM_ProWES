import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game object (ensuring its initial state is properly set)
        Game game = new Game();
        
        // Example demo ticks
        game.tick(); // Example demo tick, this should run without any issues based on initial state
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private final int BIRD_X = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private final int PIPE_WIDTH = 2;
        private final int SPEED = 1;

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
            if (!gameOver) {
                tickGravityMove();
                tickBirdMovement();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        private void tickGravityMove() {
            vy += 1;
        }

        private void tickBirdMovement() {
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Checking for horizontal overlap at the leading edge where bird stands
                if (pipe.x <= BIRD_X && BIRD_X <= pipe.x + PIPE_WIDTH - 1) {
                    // Checking for vertical overlap outside the safe gap
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Checking for trailing edge pass event
                if (pipe.x + PIPE_WIDTH == BIRD_X && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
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