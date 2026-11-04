/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final double WINDOW_HEIGHT = 500.0;
    
    /** The width of the game window */
    private static final double WINDOW_WIDTH = 400.0;
    
    /** The size of the bird */
    private static final double BIRD_SIZE = 30.0;

    /**
     * Detects if the bird has collided with a pipe or the ground/ceiling.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        double birdX = WINDOW_WIDTH / 4; // Assuming bird is always at this x position
        double birdY = bird.getY();
        
        // Check collision with ceiling
        if (birdY < 0) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + BIRD_SIZE > WINDOW_HEIGHT) {
            return true;
        }
        
        // Check collision with pipe
        return checkPipeCollision(birdX, birdY, bird, pipe);
    }
    
    /**
     * Helper method to check pipe collision.
     *
     * @param birdX the bird's x position
     * @param birdY the bird's y position
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    private boolean checkPipeCollision(double birdX, double birdY, Bird bird, Pipe pipe) {
        double pipeX = pipe.getX();
        double pipeWidth = pipe.getWidth();
        double topHeight = pipe.getTopHeight();
        double pipeGap = pipe.getPipeGap();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + BIRD_SIZE > pipeX && birdX < pipeX + pipeWidth) {
            // Check collision with top pipe
            if (birdY < topHeight) {
                return true;
            }
            
            // Check collision with bottom pipe
            if (birdY + BIRD_SIZE > topHeight + pipeGap) {
                return true;
            }
        }
        
        return false;
    }
}