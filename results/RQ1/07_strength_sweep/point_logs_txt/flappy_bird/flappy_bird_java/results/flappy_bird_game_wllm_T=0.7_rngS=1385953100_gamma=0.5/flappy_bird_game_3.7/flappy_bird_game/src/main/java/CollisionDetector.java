/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure collision rules without any environment dependencies.
 */
public class CollisionDetector {
    
    /** 
     * Detects if the bird collides with any pipe.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30;  // Assuming bird width is 30 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        int topPipeY = pipe.getTopPipeY();
        int bottomPipeY = pipe.getBottomPipeY();
        int gapSize = pipe.getGapSize();
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = (
            birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY < topPipeY + pipeHeight
        );
        
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = (
            birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY + birdHeight > bottomPipeY
        );
        
        return topPipeCollision || bottomPipeCollision;
    }
}