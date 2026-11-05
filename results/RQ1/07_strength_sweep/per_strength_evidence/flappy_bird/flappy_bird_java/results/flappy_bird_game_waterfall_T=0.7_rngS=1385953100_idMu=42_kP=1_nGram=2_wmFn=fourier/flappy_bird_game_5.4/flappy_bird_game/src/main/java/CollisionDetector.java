/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default collision threshold for bird and pipe boundaries */
    private static final int COLLISION_THRESHOLD = 5;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object in the game
     * @param pipe the pipe object to check collision against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe dimensions and positions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeY = pipe.getBottomPipeY();
        
        // Define bird's bounding box (simplified as a rectangle)
        int birdLeft = birdX;
        int birdRight = birdX + 20; // Assuming bird width is 20
        int birdTop = birdY;
        int birdBottom = birdY + 20; // Assuming bird height is 20
        
        // Define pipe bounding boxes
        // Top pipe bounding box
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Bottom pipe bounding box
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = bottomPipeY;
        int bottomPipeBottom = 600; // Assuming game height is 600
        
        // Check collision with top pipe
        if (birdRight > topPipeLeft && 
            birdLeft < topPipeRight && 
            birdBottom > topPipeTop && 
            birdTop < topPipeBottom) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdRight > bottomPipeLeft && 
            birdLeft < bottomPipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}