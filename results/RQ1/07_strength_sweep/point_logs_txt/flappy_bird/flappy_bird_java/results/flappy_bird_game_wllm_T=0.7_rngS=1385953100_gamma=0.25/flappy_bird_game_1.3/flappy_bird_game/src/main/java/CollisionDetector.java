/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the pipes */
    private static final int PIPE_WIDTH = 50;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int BOTTOM_PIPE_HEIGHT = 200;
    
    /** Default gap between pipes */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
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
        int gap = pipe.getGap();
        
        // Check if bird is within the pipe's horizontal range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > topPipeHeight + gap) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY + BIRD_HEIGHT > 500 || birdY < 0) {
            return true;
        }
        
        return false;
    }
}