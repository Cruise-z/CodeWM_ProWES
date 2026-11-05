/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** The height of the game screen for boundary checking. */
    private static final int SCREEN_HEIGHT = 400;
    
    /** The width of the game screen for boundary checking. */
    private static final int SCREEN_WIDTH = 400;
    
    /** The margin from the top and bottom boundaries for collision detection. */
    private static final int BOUNDARY_MARGIN = 10;
    
    /**
     * Detects if the bird has collided with a pipe or the ground/ceiling.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() <= BOUNDARY_MARGIN || 
            bird.getYPosition() + bird.getHeight() >= SCREEN_HEIGHT - BOUNDARY_MARGIN) {
            return true;
        }
        
        // Get bird's bounding box
        int birdLeft = 50; // Fixed x position of bird
        int birdRight = birdLeft + bird.getWidth();
        int birdTop = (int) bird.getYPosition();
        int birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding boxes
        int pipeLeft = (int) pipe.getXPosition();
        int pipeRight = pipeLeft + pipe.getWidth();
        int pipeTop = 0;
        int pipeBottom = pipe.getTopPipeHeight();
        
        // Check collision with top pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > pipeTop && 
            birdTop < pipeBottom) {
            return true;
        }
        
        // Get bottom pipe's bounding box
        int bottomPipeTop = pipe.getBottomPipeY();
        int bottomPipeBottom = bottomPipeTop + pipe.getBottomPipeHeight();
        
        // Check collision with bottom pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom) {
            return true;
        }
        
        return false;
    }
}