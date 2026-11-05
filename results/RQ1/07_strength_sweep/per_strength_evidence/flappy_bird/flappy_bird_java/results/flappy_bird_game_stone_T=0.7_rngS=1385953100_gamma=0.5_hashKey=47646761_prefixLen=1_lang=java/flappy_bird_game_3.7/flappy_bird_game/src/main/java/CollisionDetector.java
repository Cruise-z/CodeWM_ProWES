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
    private static final double GROUND_LEVEL = 500.0;
    
    /**
     * Detects if the bird has collided with a pipe or the ground.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        double birdX = 100; // Fixed x position of the bird
        double birdY = bird.getY();
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with pipe
        if (birdX + BIRD_WIDTH > pipe.getX() && 
            birdX < pipe.getX() + pipe.getWidth()) {
            
            // Top pipe collision
            if (birdY < pipe.getTopHeight()) {
                return true;
            }
            
            // Bottom pipe collision
            if (birdY + BIRD_HEIGHT > pipe.getTopHeight() + pipe.getGap()) {
                return true;
            }
        }
        
        return false;
    }
}