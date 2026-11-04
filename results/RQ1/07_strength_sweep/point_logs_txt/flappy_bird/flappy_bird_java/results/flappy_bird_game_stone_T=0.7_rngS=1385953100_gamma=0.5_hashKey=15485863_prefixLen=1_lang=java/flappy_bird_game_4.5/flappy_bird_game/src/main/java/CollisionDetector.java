/**
 * CollisionDetector handles the detection of collisions between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipes the list of pipes to check against
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's position and dimensions
        double birdX = bird.getYPosition();
        double birdY = bird.getYPosition();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Check if bird is within the horizontal bounds of the pipe
            if (birdX + birdWidth > pipe.getXPosition() && 
                birdX < pipe.getXPosition() + pipe.getWidth()) {
                
                // Check collision with top pipe
                if (birdY < pipe.getTopHeight()) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (birdY + birdHeight > pipe.getBottomY()) {
                    return true;
                }
            }
        }
        
        return false;
    }
}