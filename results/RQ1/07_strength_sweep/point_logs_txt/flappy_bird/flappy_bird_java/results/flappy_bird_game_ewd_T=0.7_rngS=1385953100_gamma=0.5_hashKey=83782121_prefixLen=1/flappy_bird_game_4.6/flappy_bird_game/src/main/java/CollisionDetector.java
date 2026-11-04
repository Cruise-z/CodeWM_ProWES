/**
 * Detects collisions between the bird and pipes or ground in the Flappy Bird game.
 * This class contains pure rule logic for collision detection without any UI dependencies.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The ground level y-coordinate */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;

    /**
     * Detects if there is a collision between the bird and pipes or ground.
     *
     * @param bird the bird object
     * @param pipes the list of pipes
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground
        if (bird.getY() + bird.getHeight() > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getY() < 0) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            // Check if bird is within pipe's horizontal boundaries
            if (bird.getX() + bird.getWidth() > pipe.getX() && 
                bird.getX() < pipe.getX() + pipe.getWidth()) {
                
                // Check if bird is above top pipe or below bottom pipe
                if (bird.getY() < pipe.getTopHeight() || 
                    bird.getY() + bird.getHeight() > pipe.getBottomY()) {
                    return true;
                }
            }
        }
        
        return false;
    }
}