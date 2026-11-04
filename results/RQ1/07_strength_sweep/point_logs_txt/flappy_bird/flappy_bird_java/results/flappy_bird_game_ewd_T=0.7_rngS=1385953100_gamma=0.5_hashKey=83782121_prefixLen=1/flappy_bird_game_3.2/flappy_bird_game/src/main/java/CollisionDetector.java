/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the ground.
     * 
     * @param bird the bird object to check
     * @param groundLevel the y-coordinate of the ground
     * @return true if collision with ground occurs, false otherwise
     */
    public boolean checkGroundCollision(Bird bird, double groundLevel) {
        return bird.getY() + bird.getHeight() > groundLevel;
    }
    
    /**
     * Checks if the bird collides with the ceiling.
     * 
     * @param bird the bird object to check
     * @param ceilingLevel the y-coordinate of the ceiling
     * @return true if collision with ceiling occurs, false otherwise
     */
    public boolean checkCeilingCollision(Bird bird, double ceilingLevel) {
        return bird.getY() < ceilingLevel;
    }
    
    /**
     * Checks if the bird collides with a pipe.
     * 
     * @param bird the bird object to check
     * @param pipe the pipe object to check against
     * @return true if collision with pipe occurs, false otherwise
     */
    public boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Check if bird's x position intersects with pipe's x position
        if (bird.getX() + bird.getWidth() > pipe.getX() && 
            bird.getX() < pipe.getX() + pipe.getWidth()) {
            
            // Check if bird's y position intersects with top pipe
            if (bird.getY() < pipe.getTopHeight()) {
                return true;
            }
            
            // Check if bird's y position intersects with bottom pipe
            if (bird.getY() + bird.getHeight() > pipe.getBottomPipeY()) {
                return true;
            }
        }
        
        return false;
    }
}