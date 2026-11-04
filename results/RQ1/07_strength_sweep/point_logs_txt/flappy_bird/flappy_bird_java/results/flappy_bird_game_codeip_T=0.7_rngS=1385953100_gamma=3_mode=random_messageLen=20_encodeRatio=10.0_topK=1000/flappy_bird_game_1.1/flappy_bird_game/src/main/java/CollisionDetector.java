/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /** The width of the bird */
    private static final double BIRD_WIDTH = 40.0;
    
    /** The height of the bird */
    private static final double BIRD_HEIGHT = 30.0;
    
    /** The ground level */
    private static final double GROUND_LEVEL = 600.0;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        double birdX = 100.0; // Assuming bird starts at x=100
        double birdY = bird.getYPosition();
        
        // Get pipe positions and dimensions
        double pipeX = pipe.getXPosition();
        double topPipeHeight = pipe.getTopPipeHeight();
        double bottomPipeHeight = pipe.getBottomPipeHeight();
        double pipeWidth = Pipe.getPipeWidth();
        
        // Check collision with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + BIRD_HEIGHT > 600.0 - bottomPipeHeight) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT > GROUND_LEVEL) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}