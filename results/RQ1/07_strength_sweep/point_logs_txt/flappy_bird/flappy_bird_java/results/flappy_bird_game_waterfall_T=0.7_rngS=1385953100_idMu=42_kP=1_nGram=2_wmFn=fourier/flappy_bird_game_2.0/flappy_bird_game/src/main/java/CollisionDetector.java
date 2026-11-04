/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision purposes */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird for collision purposes */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the pipe for collision purposes */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap between pipes for collision purposes */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird's x position is within the pipe's x range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird's y position collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird's y position collides with bottom pipe
            if (birdY + BIRD_HEIGHT > 500 - bottomPipeHeight) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}