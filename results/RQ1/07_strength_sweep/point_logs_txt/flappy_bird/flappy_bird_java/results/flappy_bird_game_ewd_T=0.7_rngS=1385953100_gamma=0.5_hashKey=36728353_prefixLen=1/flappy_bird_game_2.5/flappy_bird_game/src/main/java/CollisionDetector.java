/**
 * CollisionDetector class handles the detection of collisions between game entities.
 * It provides methods to check if the bird collides with pipes or the ground/ceiling.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** The ground level */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;
    
    /** The ceiling level */
    private static final int CEILING_LEVEL = 0;

    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird's coordinates and dimensions
        double birdX = bird.getX();
        double birdY = bird.getY();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Get pipe's coordinates and dimensions
        double pipeX = pipe.getX();
        double topHeight = pipe.getTopHeight();
        double bottomHeight = pipe.getBottomHeight();
        int pipeWidth = pipe.getWidth();
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = 
            birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY < topHeight;
            
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = 
            birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY + birdHeight > WINDOW_HEIGHT - bottomHeight;
            
        return topPipeCollision || bottomPipeCollision;
    }

    /**
     * Detects if the bird has collided with the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if collision with ground or ceiling detected, false otherwise
     */
    public boolean detectGroundOrCeilingCollision(Bird bird) {
        double birdY = bird.getY();
        
        // Check if bird hits the ground
        if (birdY + bird.getHeight() >= GROUND_LEVEL) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY <= CEILING_LEVEL) {
            return true;
        }
        
        return false;
    }
}