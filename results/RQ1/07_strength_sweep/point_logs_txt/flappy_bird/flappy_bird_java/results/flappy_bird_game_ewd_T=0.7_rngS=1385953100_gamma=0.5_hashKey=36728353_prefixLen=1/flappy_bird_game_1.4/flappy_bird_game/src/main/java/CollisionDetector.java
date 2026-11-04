/**
 * CollisionDetector class handles the detection of collisions between game entities.
 * It provides methods to check if the bird collides with pipes or the ground/ceiling.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;
    
    /** The ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object to check collision for
     * @param pipe the pipe object to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird coordinates and dimensions
        double birdX = bird.getX();
        double birdY = bird.getY();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Get pipe coordinates and dimensions
        double pipeX = pipe.getX();
        double topPipeHeight = pipe.getTopHeight();
        double bottomPipeHeight = pipe.getBottomHeight();
        int pipeWidth = pipe.getWidth();
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = 
            birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight;
            
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = 
            birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > WINDOW_HEIGHT - bottomPipeHeight;
            
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Detects if the bird has collided with the ground or ceiling.
     * 
     * @param bird the bird object to check collision for
     * @return true if collision with ground or ceiling occurs, false otherwise
     */
    public boolean detectGroundCeilingCollision(Bird bird) {
        double birdY = bird.getY();
        
        // Check if bird hits the ground
        boolean groundCollision = birdY + bird.getHeight() >= GROUND_LEVEL;
        
        // Check if bird hits the ceiling
        boolean ceilingCollision = birdY <= CEILING_LEVEL;
        
        return groundCollision || ceilingCollision;
    }
}