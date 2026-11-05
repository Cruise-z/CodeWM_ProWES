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
    /** Minimum y position for top pipe */
    private static final int MIN_TOP_PIPE_Y = 50;
    /** Maximum y position for top pipe */
    private static final int MAX_TOP_PIPE_Y = 350;
    /** Screen height */
    private static final int SCREEN_HEIGHT = 500;

    /**
     * Detects if the bird has collided with any pipes or the ground/ceiling.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if a collision occurred, false otherwise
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
        
        // Check if bird hits the ground or ceiling
        if (birdY + BIRD_HEIGHT > SCREEN_HEIGHT || birdY < 0) {
            return true;
        }
        
        // Check if bird hits the pipe
        // Check if bird is within pipe's horizontal bounds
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
        
        return false;
    }
}