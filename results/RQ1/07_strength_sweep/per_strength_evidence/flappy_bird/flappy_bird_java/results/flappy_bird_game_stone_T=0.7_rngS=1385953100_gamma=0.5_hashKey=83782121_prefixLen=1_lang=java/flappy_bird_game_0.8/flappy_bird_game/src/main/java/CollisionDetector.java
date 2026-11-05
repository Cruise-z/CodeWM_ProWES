/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Screen width for boundary checking */
    private static final int SCREEN_WIDTH = 400;
    
    /** Screen height for boundary checking */
    private static final int SCREEN_HEIGHT = 400;
    
    /** Ground height for ground collision */
    private static final int GROUND_HEIGHT = 50;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's properties
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + 20 > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + 20 > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        // Check if bird hits the ground
        if (birdY + 20 > SCREEN_HEIGHT - GROUND_HEIGHT) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}