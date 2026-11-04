/**
 * CollisionDetector class handles the detection of collisions between
 * the bird and pipes in the Flappy Bird game.
 */
public class CollisionDetector {
    
    /** Default collision threshold for bird and pipe */
    private static final int COLLISION_THRESHOLD = 5;
    
    /**
     * Detects if the bird has collided with a pipe.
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
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gap = pipe.getGap();
        
        // Define pipe boundaries
        int pipeLeft = pipeX;
        int pipeRight = pipeX + pipeWidth;
        int pipeTop = 0;
        int pipeBottom = topPipeHeight;
        int pipeTopBottom = pipeBottom + gap;
        int pipeBottomTop = pipeTopBottom;
        int pipeBottomBottom = pipeTopBottom + bottomPipeHeight;
        
        // Check if bird is within pipe horizontal range
        if (birdX + COLLISION_THRESHOLD > pipeLeft && 
            birdX - COLLISION_THRESHOLD < pipeRight) {
            
            // Check collision with top pipe
            if (birdY - COLLISION_THRESHOLD < pipeBottom) {
                return true;
            }
            
            // Check collision with bottom pipe
            if (birdY + COLLISION_THRESHOLD > pipeBottomTop) {
                return true;
            }
        }
        
        return false;
    }
}