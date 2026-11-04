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
     * @param bird the bird object
     * @param pipes the list of pipes to check against
     * @return true if collision detected, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird boundaries
        double birdLeft = bird.getX();
        double birdRight = bird.getX() + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = bird.getY() + bird.getHeight();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Get pipe boundaries
            double pipeLeft = pipe.getX();
            double pipeRight = pipe.getX() + pipe.getWidth();
            double pipeTopHeight = pipe.getTopHeight();
            double pipeBottomHeight = pipe.getBottomHeight();
            
            // Check if bird is within pipe horizontal bounds
            if (birdRight > pipeLeft && birdLeft < pipeRight) {
                // Check collision with top pipe
                if (birdTop < pipeTopHeight) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (birdBottom > WINDOW_HEIGHT - pipeBottomHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Detects if the bird has collided with the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if collision with ground or ceiling detected, false otherwise
     */
    public boolean detectGroundCeilingCollision(Bird bird) {
        double birdBottom = bird.getY() + bird.getHeight();
        double birdTop = bird.getY();
        
        // Check collision with ground
        if (birdBottom >= GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdTop <= CEILING_LEVEL) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Detects if the bird has collided with anything (pipes, ground, or ceiling).
     * 
     * @param bird the bird object
     * @param pipes the list of pipes to check against
     * @return true if any collision is detected, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        return detectPipeCollision(bird, pipes) || detectGroundCeilingCollision(bird);
    }
}