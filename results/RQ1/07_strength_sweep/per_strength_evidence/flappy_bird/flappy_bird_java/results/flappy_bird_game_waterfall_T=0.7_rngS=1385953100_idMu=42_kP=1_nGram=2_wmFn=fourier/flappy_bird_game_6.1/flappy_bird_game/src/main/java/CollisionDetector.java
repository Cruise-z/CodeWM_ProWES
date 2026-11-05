/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default collision threshold for bird and pipe boundaries */
    private static final int COLLISION_THRESHOLD = 5;
    
    /**
     * Detects if the bird has collided with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30; // Assuming standard bird width
        int birdHeight = 30; // Assuming standard bird height
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gap = pipe.getGap();
        
        // Define pipe boundaries
        int pipeTopY = 0;
        int pipeBottomY = topPipeHeight + gap;
        int pipeRightX = pipeX + pipeWidth;
        
        // Check collision with top pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeRightX && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeRightX && 
            birdY + birdHeight > pipeBottomY) {
            return true;
        }
        
        // Check ground collision
        if (birdY + birdHeight >= 500) { // Assuming ground at y=500
            return true;
        }
        
        // Check ceiling collision
        if (birdY <= 0) {
            return true;
        }
        
        return false;
    }
}