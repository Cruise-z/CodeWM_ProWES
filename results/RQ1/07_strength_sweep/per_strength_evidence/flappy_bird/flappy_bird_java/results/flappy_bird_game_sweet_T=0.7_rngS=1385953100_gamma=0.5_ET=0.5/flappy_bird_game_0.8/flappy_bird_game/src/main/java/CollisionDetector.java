/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    /** Height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    /** Width of the pipe for collision detection */
    private static final int PIPE_WIDTH = 50;
    /** Height of the screen for boundary checking */
    private static final int SCREEN_HEIGHT = 400;
    
    /**
     * Detects if the bird has collided with a pipe or the ground/ceiling.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe properties
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird hits top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            // Check if bird hits bottom pipe
            if (birdY + BIRD_HEIGHT > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY < 0 || birdY + BIRD_HEIGHT > SCREEN_HEIGHT) {
            return true;
        }
        
        return false;
    }
}