/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /** The width of the bird */
    private static final double BIRD_WIDTH = 40.0;
    
    /** The height of the bird */
    private static final double BIRD_HEIGHT = 30.0;
    
    /** The ground level y-coordinate */
    private static final double GROUND_LEVEL = 550.0;

    /**
     * Detects if the bird has collided with a pipe or the ground.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        double birdX = 100; // Assuming bird starts at x=100
        double birdY = bird.getY();
        
        // Get pipe properties
        double pipeX = pipe.getX();
        double pipeTopHeight = pipe.getTopHeight();
        double pipeBottomY = pipe.getBottomPipeTopY();
        double pipeWidth = pipe.getWidth();
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY < 0) {
            return true;
        }
        
        // Check collision with pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth) {
            
            // Collision with top pipe
            if (birdY < pipeTopHeight) {
                return true;
            }
            
            // Collision with bottom pipe
            if (birdY + BIRD_HEIGHT > pipeBottomY) {
                return true;
            }
        }
        
        return false;
    }
}