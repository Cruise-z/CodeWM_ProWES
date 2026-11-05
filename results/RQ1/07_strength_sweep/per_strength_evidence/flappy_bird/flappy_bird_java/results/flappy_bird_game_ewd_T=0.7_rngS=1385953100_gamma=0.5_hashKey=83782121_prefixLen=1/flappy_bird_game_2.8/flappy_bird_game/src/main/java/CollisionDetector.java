/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the ground.
     * 
     * @param bird the bird object
     * @param groundLevel the y-coordinate of the ground
     * @return true if collision with ground occurs, false otherwise
     */
    public boolean checkGroundCollision(Bird bird, double groundLevel) {
        return bird.getY() + bird.getHeight() >= groundLevel;
    }
    
    /**
     * Checks if the bird collides with the ceiling.
     * 
     * @param bird the bird object
     * @param ceilingLevel the y-coordinate of the ceiling
     * @return true if collision with ceiling occurs, false otherwise
     */
    public boolean checkCeilingCollision(Bird bird, double ceilingLevel) {
        return bird.getY() <= ceilingLevel;
    }
    
    /**
     * Checks if the bird collides with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision with pipe occurs, false otherwise
     */
    public boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Check if bird's x coordinate is within pipe's horizontal range
        if (bird.getX() + bird.getWidth() > pipe.getX() && 
            bird.getX() < pipe.getX() + pipe.getWidth()) {
            
            // Check if bird's y coordinate is outside the pipe gap
            if (bird.getY() < pipe.getTopHeight() || 
                bird.getY() + bird.getHeight() > pipe.getBottomPipeY()) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks if the bird has passed a pipe (scoring condition).
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean checkPassPipe(Bird bird, Pipe pipe) {
        // Bird passes pipe when its right edge crosses pipe's left edge
        return bird.getX() + bird.getWidth() > pipe.getX() && 
               bird.getX() < pipe.getX() + pipe.getWidth();
    }
}