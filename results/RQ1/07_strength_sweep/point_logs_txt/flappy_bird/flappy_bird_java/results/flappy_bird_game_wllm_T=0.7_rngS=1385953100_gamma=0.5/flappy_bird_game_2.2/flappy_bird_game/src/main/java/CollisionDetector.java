/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default bird radius for collision detection */
    private static final int BIRD_RADIUS = 15;
    
    /** Default pipe width for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap size between pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Screen height for boundary checking */
    private static final int SCREEN_HEIGHT = 600;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        int pipeX = pipe.getXPosition();
        int gapPosition = pipe.getGapPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is within pipe horizontal bounds
        if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + PIPE_WIDTH) {
            
            // Check if bird collides with top pipe
            if (birdY - BIRD_RADIUS < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_RADIUS > gapPosition + DEFAULT_GAP_SIZE) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY - BIRD_RADIUS < 0 || birdY + BIRD_RADIUS > SCREEN_HEIGHT) {
            return true;
        }
        
        return false;
    }
}