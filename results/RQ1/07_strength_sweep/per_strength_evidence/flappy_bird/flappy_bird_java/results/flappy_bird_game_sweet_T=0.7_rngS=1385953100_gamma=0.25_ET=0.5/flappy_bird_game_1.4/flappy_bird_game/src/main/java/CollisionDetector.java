/**
 * Detects collisions between the bird and pipes or ground in the Flappy Bird game.
 * Implements pure collision rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Height of the ground level */
    private static final int GROUND_HEIGHT = 550;
    /** Width of the bird */
    private static final int BIRD_WIDTH = 30;
    /** Height of the bird */
    private static final int BIRD_HEIGHT = 30;
    /** Width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if there is a collision between the bird and pipes or ground.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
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
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT > GROUND_HEIGHT) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY < 0) {
            return true;
        }
        
        // Check collision with pipes
        // Only check collision if bird is within pipe's horizontal range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check collision with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check collision with bottom pipe
            if (birdY + BIRD_HEIGHT > GROUND_HEIGHT - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
}