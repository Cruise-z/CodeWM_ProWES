/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe or with the ground/ceiling.
     * 
     * @param bird The bird object to check for collisions
     * @param pipes The list of pipes to check for collisions
     * @param groundY The y-coordinate of the ground level
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes, double groundY) {
        // Check collision with ground or ceiling
        if (bird.getY() <= 0 || bird.getY() + bird.getHeight() >= groundY) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Check if bird's x coordinate is within pipe's horizontal range
            if (bird.getX() + bird.getWidth() > pipe.getX() && 
                bird.getX() < pipe.getX() + pipe.getWidth()) {
                
                // Check if bird's y coordinate is outside the pipe gap
                if (bird.getY() < pipe.getTopHeight() || 
                    bird.getY() + bird.getHeight() > pipe.getBottomStartY()) {
                    return true;
                }
            }
        }
        
        return false;
    }
}