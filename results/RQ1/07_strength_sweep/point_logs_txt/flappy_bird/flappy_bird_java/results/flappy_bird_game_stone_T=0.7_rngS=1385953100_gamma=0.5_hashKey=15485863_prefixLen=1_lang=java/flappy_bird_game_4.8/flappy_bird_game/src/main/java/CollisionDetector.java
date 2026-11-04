/**
 * CollisionDetector handles the detection of collisions between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with a pipe or the ground.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @param groundY the y-coordinate of the ground
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, double groundY) {
        // Get bird's position and dimensions
        double birdX = 0; // Assuming bird is always at x=0 for simplicity
        double birdY = bird.getYPosition();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Get pipe's properties
        double pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopHeight();
        double bottomPipeY = pipe.getBottomY();
        
        // Check collision with top pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > bottomPipeY) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + birdHeight > groundY) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}