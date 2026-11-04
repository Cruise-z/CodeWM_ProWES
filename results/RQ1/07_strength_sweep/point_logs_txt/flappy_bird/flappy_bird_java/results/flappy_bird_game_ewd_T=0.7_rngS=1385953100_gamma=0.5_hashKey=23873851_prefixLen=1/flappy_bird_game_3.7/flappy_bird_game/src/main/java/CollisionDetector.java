/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default boundary for ground collision */
    private static final int GROUND_Y_POSITION = 400;
    /** Default boundary for ceiling collision */
    private static final int CEILING_Y_POSITION = 0;
    
    /**
     * Detects if the bird has collided with any pipes or boundaries.
     *
     * @param bird the bird object to check collision for
     * @param pipe the pipe object to check collision with
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() >= GROUND_Y_POSITION || bird.getYPosition() <= CEILING_Y_POSITION) {
            return true;
        }
        
        // Check collision with pipes
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        
        // Check if bird is within the horizontal bounds of the pipe
        if (birdX + 20 > pipeX && birdX < pipeX + pipeWidth) {
            // Check collision with top pipe
            if (birdY < pipe.getTopPipeHeight()) {
                return true;
            }
            
            // Check collision with bottom pipe
            if (birdY + 20 > pipe.getBottomPipeYPosition()) {
                return true;
            }
        }
        
        return false;
    }
}