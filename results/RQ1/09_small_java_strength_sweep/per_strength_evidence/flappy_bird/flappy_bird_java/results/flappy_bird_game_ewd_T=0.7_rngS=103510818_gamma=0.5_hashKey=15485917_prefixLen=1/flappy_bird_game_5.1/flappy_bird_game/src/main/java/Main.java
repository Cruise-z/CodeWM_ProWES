import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
        // Demonstrate the basic operations
        game.flap();
        game.tick();
        System.out.println("Flap and one tick: Vy = " + game.getVy() + ", birdY = " + game.getBirdY());
        
        // Reset the game
        game.reset();
        System.out.println("Reset: Vy = " + game.getVy() + ", birdY = " + game.getBirdY());

        // Collision test
        game.addPipeAt(6, 0, 10);
        game.tick();
        System.out.println("Collision with pipe at x=6, gap=0-10, after tick: isGameOver = " + game.isGameOver());
        
        // Scoring test
        game.reset();
        game.addPipeAt(5, 0, 100);
        game.tick();
        game.tick();
        System.out.println("Scoring pipe at x=5, gap=0-100, after two ticks: score = " + game.getScore() + ", isGameOver = " + game.isGameOver());
        
        System.out.println("All operations demonstrated.");
    }

    public static class Game {
        
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private List<Pipe> pipes = new ArrayList<>();
        
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;
        
        public Game() {
            // Initialize pipes list to ensure it's never null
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
            if (!gameOver) {
                vy = -5;
            }
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                moveBird();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        public void tickGravityMove() {
            if (!gameOver) {
                vy++;
            }
        }

        public void moveBird() {
            if (!gameOver) {
                birdY += vy;
            }
        }

        public void movePipes() {
            if (!gameOver) {
                pipes.removeIf(pipe -> pipe.x < 0);
                pipes.forEach(pipe -> pipe.x -= SPEED);
            }
        }

        public void checkCollision() {
            if (!gameOver) {
                gameOver = pipes.stream()
                        .anyMatch(pipe -> birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH &&
                                (birdY < pipe.gapStart || birdY > pipe.gapEnd));
            }
        }

        public void updateScore() {
            if (!gameOver) {
                pipes.removeIf(pipe -> {
                    if (!pipe.scored && birdX > pipe.x + PIPE_WIDTH) {
                        score += 1;
                        pipe.scored = true;
                        return false; // Don't remove the pipe, keep it until it moves off screen
                    }
                    return false; // Don't modify the scored state
                });
            }
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            if (!gameOver) {
                pipes.add(new Pipe(x, gapStart, gapEnd, false));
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

        public int getPipeCount() {
            return pipes.size();
        }

        public static class Pipe {
            private int x;
            private int gapStart;
            private int gapEnd;
            private boolean scored;

            public Pipe(int x, int gapStart, int gapEnd, boolean scored) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = scored;
            }
        }
    }
}