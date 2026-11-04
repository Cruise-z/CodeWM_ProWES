/**
 * CollisionDetector class handles the detection of collisions between game elements.
 * It provides methods to check if the bird has collided with pipes or ground/ceiling.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int SCREEN_HEIGHT = 400;
    
    /** Default width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default ground level position */
    private static final int GROUND_LEVEL = SCREEN_HEIGHT - 20;
    
    /** Default ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object to check collision for
     * @param pipe the pipe object to check collision with
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's properties
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gap = pipe.getGap();
        
        // Check collision with top pipe
        if (birdX + 20 > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + 20 > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + 20 > topPipeHeight + gap) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Detects if the bird has hit the ground or ceiling.
     * 
     * @param bird the bird object to check collision for
     * @return true if collision with ground or ceiling detected, false otherwise
     */
    public boolean detectGroundCeilingCollision(Bird bird) {
        int birdY = bird.getYPosition();
        
        // Check if bird hits the ground
        if (birdY >= GROUND_LEVEL) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY <= CEILING_LEVEL) {
            return true;
        }
        
        return false;
    }
}