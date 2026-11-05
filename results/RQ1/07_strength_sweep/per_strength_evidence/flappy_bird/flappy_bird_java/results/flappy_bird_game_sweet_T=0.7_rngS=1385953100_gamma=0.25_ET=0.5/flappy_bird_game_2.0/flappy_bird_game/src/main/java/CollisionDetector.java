/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class contains pure rule logic for collision detection.
 */
public class CollisionDetector {
    
    /** Width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    /** Height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    /** Width of the pipe for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if the bird has collided with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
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
        
        // Check if bird is within the horizontal range of the pipe
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        return false;
    }
}