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
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe positions and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeY = pipe.getTopPipeY();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeY = pipe.getBottomPipeY();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check collision with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > bottomPipeY) {
            return true;
        }
        
        return false;
    }
}