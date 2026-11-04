/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe or with the ground or ceiling.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check for collisions
     * @param groundLevel the y-coordinate of the ground
     * @param ceilingLevel the y-coordinate of the ceiling
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes, double groundLevel, double ceilingLevel) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() + bird.getHeight() > groundLevel || bird.getYPosition() < ceilingLevel) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Check if bird's x position is within the pipe's horizontal boundaries
            if (bird.getYPosition() < pipe.getTopHeight() && 
                bird.getYPosition() + bird.getHeight() > pipe.getTopHeight() && 
                bird.getYPosition() + bird.getHeight() > pipe.getTopHeight() + pipe.getGap()) {
                // Bird is passing through the gap, no collision
                continue;
            }
            
            // Check if bird's x position is within the pipe's horizontal boundaries
            if (bird.getYPosition() + bird.getWidth() > pipe.getXPosition() && 
                bird.getYPosition() < pipe.getXPosition() + pipe.getWidth()) {
                // Bird is colliding with pipe
                return true;
            }
        }
        
        return false;
    }
}