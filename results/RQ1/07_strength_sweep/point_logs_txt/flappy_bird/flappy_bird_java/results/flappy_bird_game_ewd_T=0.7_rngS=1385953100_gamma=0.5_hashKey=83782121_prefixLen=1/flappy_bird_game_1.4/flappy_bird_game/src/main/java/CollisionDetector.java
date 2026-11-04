/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe or with the ground or ceiling.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check for collisions
     * @param screenHeight the height of the game screen
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes, int screenHeight) {
        // Check collision with ground or ceiling
        if (bird.getYPosition() < 0 || bird.getYPosition() + bird.getHeight() > screenHeight) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Check if bird is within the pipe's horizontal range
            if (bird.getXPosition() + bird.getWidth() > pipe.getXPosition() && 
                bird.getXPosition() < pipe.getXPosition() + Pipe.getWidth()) {
                
                // Check if bird is above the bottom of the top pipe or below the top of the bottom pipe
                if (bird.getYPosition() < pipe.getTopHeight() || 
                    bird.getYPosition() + bird.getHeight() > pipe.getTopHeight() + Pipe.getGap()) {
                    return true;
                }
            }
        }
        
        return false;
    }
}