// src/main/java/Main.java

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point of the application, starts and immediately returns
        Game game = new Game();
        game.tick(); // Example tick to demonstrate usage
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
            reset(); // Initialize the game with the initial state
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
            vy = -5; // Instantaneously set vy to -5, affecting the next tick
        }

        public void tick() {
            tickGravityMove(); // Update velocity due to gravity
            birdY += vy;     // Move the bird according to the vertical velocity
            movePipes();     // Move the pipes horizontally across the screen
            checkCollision(); // Check collisions between bird and pipes
            updateScore();   // Update the score if appropriate pipes are passed
        }

        private void tickGravityMove() {
            vy += 1;  // Gravity pulls the bird down
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;  // Move each pipe to the left by SPEED units
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Horizontal inclusion check
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH - 1) {
                    // Vertical inclusion check
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;  // Overlapping but out of gap results in game over
                    } 
                }
                // Full horizontal exclusion (bird passed the right side)
                if (birdX - 1 > pipe.x) {
                    pipe.scored = true;  // Pipe will not affect score further
                }
            }
        }

        private void updateScore() {
            for (int i = pipes.size() - 1; i >= 0; i--) {
                Pipe pipe = pipes.get(i);
                if (birdX - 1 > pipe.x) {
                    if (!pipe.scored) {
                        pipe.scored = true;  // Pipe passed by, mark as counted in score
                        score++;             // Score increment
                    } 
                }
                if (pipe.x + PIPE_WIDTH < birdX - 1) {
                    pipes.remove(p);       // Remove pipe no longer affecting gameplay on the left 
                }
            } 
        }

        public int getBirdX() {
            return birdX;  // Fixed bird horizontal location (does not move horizontally)
        }

        public int getBirdY() {
            return birdY;
        }

        public int getVy() {
            return vy;
        }

        public int getScore() {
            return score;  // Current game points based on pipes passed
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));   // Place a single pipe segment at x with a gap from gapStart up till (not including) gapEnd  
            assert pipeCountIsValid();
        }

        private boolean pipeCountIsValid() {
            for(Pipe p : pipes){  // Internal check, ensuring pipes are placed valid
                if (p == null) {
                    return false;
                }
            } 
            return true; 
        }

        public int getPipeCount(){
           return pipes.size(); // Total number currently present in the gameplay space
        } 

    }

    public static class Pipe {
        
        int x = -5;  // Pipe's left-most edge x-coordinate in the grid (initialized off-screen to left for convenience)
        int gapStart;  // Top of the inclusive pipe gap vertical space
        int gapEnd;    // First pixel below the inclusive pipe gap vertical space
        private boolean scored = false;  // Flag marking if this obstacle has already contributed a score point

        /**
        * @param x The x-coordinate of the left-most edge where the new pipe should be placed on the grid.
        * @param bottomOfGap The y-coord of the first gap space within the new pipe structure (top of gap)
        * @param topOfGap The y-coord of the first solid pixel below the new pipe structure (exclusive)
        **/
        public Pipe(int x, int topOfGap, int bottomOfGap) {
            assert isValidGap(topOfGap,bottomOfGap);
            assert isValidCoordinateRange(topOfGap,bottomOfGap);

            this.x = x;
            gapStart=topOfGap;
            gapEnd=bottomOfGap;
           
        }

       private boolean isValidGap(int topOfGap,int bottomOfGap) {
             return bottomOfGap >topOfGap;
       }

       private boolean isValidCoordinateRange (int gapTop,int gapBottom){
            assert isValidGap(topOfGap,bottomOfGap);
            assert !((gapTop>=1 && gapBottom >=1) && ((this.PIPE_WIDTH >= gapBottom-gapTop && gapTop>=1))); //Pipe can't be entirely above ground
           return true;  
       }

    }

}