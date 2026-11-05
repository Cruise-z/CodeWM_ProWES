/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** The height of the game window. */
    private static final int WINDOW_HEIGHT = 500;
    
    /** The width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /**
     * Detects if the bird has collided with a pipe or the ground/ceiling.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() <= 0 || bird.getYPosition() >= WINDOW_HEIGHT - bird.getHeight()) {
            return true;
        }
        
        // Check if bird collides with pipe
        // Get bird's bounding box
        double birdLeft = 100; // Assuming bird starts at x=100
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding boxes (top and bottom)
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTopHeight = pipe.getTopHeight();
        double pipeBottomTop = pipeTopHeight + pipe.getGap();
        double pipeBottomBottom = WINDOW_HEIGHT;
        
        // Check collision with top pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > 0 && 
            birdTop < pipeTopHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdTop < WINDOW_HEIGHT && 
            birdBottom > pipeBottomTop) {
            return true;
        }
        
        return false;
    }
}