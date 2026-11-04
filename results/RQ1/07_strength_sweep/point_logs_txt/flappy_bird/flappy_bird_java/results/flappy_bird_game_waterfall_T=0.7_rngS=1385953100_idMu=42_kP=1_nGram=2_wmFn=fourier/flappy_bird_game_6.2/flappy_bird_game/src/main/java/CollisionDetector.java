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
    
    /** Default gap size between pipes for collision purposes */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeTopHeight = pipe.getTopPipeHeight();
        int pipeBottomHeight = pipe.getBottomPipeHeight();
        int pipeWidth = PIPE_WIDTH;
        
        // Define the boundaries for collision detection
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        int pipeLeft = pipeX;
        int pipeRight = pipeX + pipeWidth;
        
        // Top pipe collision check
        if (pipeTopHeight > 0) {
            int topPipeBottom = pipeTopHeight;
            if (birdRight > pipeLeft && 
                birdLeft < pipeRight && 
                birdBottom > 0 && 
                birdTop < topPipeBottom) {
                return true;
            }
        }
        
        // Bottom pipe collision check
        if (pipeBottomHeight > 0) {
            int bottomPipeTop = 500 - pipeBottomHeight;
            if (birdRight > pipeLeft && 
                birdLeft < pipeRight && 
                birdBottom > bottomPipeTop && 
                birdTop < 500) {
                return true;
            }
        }
        
        return false;
    }
}