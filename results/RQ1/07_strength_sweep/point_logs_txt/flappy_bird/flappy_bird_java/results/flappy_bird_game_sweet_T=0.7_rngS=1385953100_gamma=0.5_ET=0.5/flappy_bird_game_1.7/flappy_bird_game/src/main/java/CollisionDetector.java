/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Screen width for boundary checking */
    private static final int SCREEN_WIDTH = 400;
    /** Screen height for boundary checking */
    private static final int SCREEN_HEIGHT = 400;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() <= 0 || bird.getYPosition() >= SCREEN_HEIGHT) {
            return true;
        }
        
        // Get bird's bounding box coordinates
        int birdLeft = bird.getXPosition();
        int birdRight = bird.getXPosition() + 20; // Assuming bird width is 20
        int birdTop = bird.getYPosition();
        int birdBottom = bird.getYPosition() + 20; // Assuming bird height is 20
        
        // Get pipe's bounding box coordinates
        int pipeLeft = pipe.getXPosition();
        int pipeRight = pipe.getXPosition() + pipe.getWidth();
        int pipeTopHeight = pipe.getTopPipeHeight();
        int pipeBottomStartY = pipeTopHeight + pipe.getGapSize();
        int pipeBottomHeight = pipe.getBottomPipeHeight();
        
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
            birdTop < SCREEN_HEIGHT && 
            birdBottom > pipeBottomStartY) {
            return true;
        }
        
        return false;
    }
}