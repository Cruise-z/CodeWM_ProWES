/**
 * Detects collisions between the bird and pipes or ground in the Flappy Bird game.
 * This class implements pure collision rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    /** The height of the game window. */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The width of the bird. */
    private static final int BIRD_WIDTH = 30;
    
    /** The height of the bird. */
    private static final int BIRD_HEIGHT = 30;
    
    /** The ground level y-coordinate. */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 10;

    /**
     * Detects if there is a collision between the bird and pipes or ground.
     *
     * @param bird the bird object
     * @param pipes the list of pipes
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground
        if (bird.getY() + BIRD_HEIGHT > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getY() < 0) {
            return true;
        }
        
        // Check collision with pipes
        double birdX = 50; // Fixed x position of the bird
        for (Pipe pipe : pipes) {
            // Check if bird is within pipe's horizontal range
            if (birdX + BIRD_WIDTH > pipe.getX() && birdX < pipe.getX() + pipe.getWidth()) {
                // Check if bird is above top pipe or below bottom pipe
                if (bird.getY() < pipe.getTopHeight() || 
                    bird.getY() + BIRD_HEIGHT > GROUND_LEVEL - pipe.getBottomHeight()) {
                    return true;
                }
            }
        }
        
        return false;
    }
}