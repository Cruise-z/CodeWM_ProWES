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
        // Main does not print or interact with the environment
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
                tickUpdatePosition();
                tickPipeMovement();
                tickCheckCollision();
                tickUpdateScore();
            }
        }

        private void tickGravityMove() {
            vy += 1;
        }

        private void tickUpdatePosition() {
            birdY += vy;
        }

        private void tickPipeMovement() {
            for (int i = pipes.size() - 1; i >= 0; i--) {
                Pipe pipe = pipes.get(i);
                pipe.move(SPEED);
                if (pipe.trailingEdge() < birdX) {
                    pipes.remove(i);
                }
            }
        }

        private void tickCheckCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.collidesWith(birdY, birdX, birdX + 1)) {
                    gameOver = true;
                    break;
                }
            }
        }

        private void tickUpdateScore() {
            if (!gameOver) {
                for (Pipe pipe : pipes) {
                    if (pipe.trailingEdge() == birdX && !pipe.scored) {
                        pipe.scored = true;
                        score++;
                    }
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
        int x;
        int gapStart;
        int gapEnd;
        boolean scored;

        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }

        public void move(int units) {
            x -= units;
        }

        public int trailingEdge() {
            return x + PIPE_WIDTH - 1;
        }

        public boolean collidesWith(int y, int birdX1, int birdX2) {
            return includesXInRange(birdX1, birdX2) && (y < gapStart || y > gapEnd);
        }

        private boolean includesXInRange(int birdX1, int birdX2) {
            return !(birdX1 > x + PIPE_WIDTH - 1 || birdX2 < x);
        }
    }
}