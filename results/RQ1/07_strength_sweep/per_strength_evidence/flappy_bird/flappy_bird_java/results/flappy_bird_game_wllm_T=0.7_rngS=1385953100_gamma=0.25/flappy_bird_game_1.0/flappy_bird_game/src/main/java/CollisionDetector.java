/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 24;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 52;
    
    /** Default height of the top pipe */
    private static final int PIPE_TOP_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int PIPE_BOTTOM_HEIGHT = 200;
    
    /**
     * Detect collision between the bird and pipes.
     * This method checks if the bird has collided with any pipe or the ground/ceiling.
     *
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check collision with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > topPipeHeight + gapSize) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT > 600) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY < 0) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}