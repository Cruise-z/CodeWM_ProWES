/**
 * Detects collisions between game entities in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the ground.
     * 
     * @param bird the bird object to check
     * @return true if the bird has hit the ground, false otherwise
     */
    public boolean isBirdGroundCollision(Bird bird) {
        return bird.getYPosition() + bird.getHeight() > 400;
    }
    
    /**
     * Checks if the bird collides with the ceiling.
     * 
     * @param bird the bird object to check
     * @return true if the bird has hit the ceiling, false otherwise
     */
    public boolean isBirdCeilingCollision(Bird bird) {
        return bird.getYPosition() < 0;
    }
    
    /**
     * Checks if the bird collides with a pipe.
     * 
     * @param bird the bird object to check
     * @param pipe the pipe object to check
     * @return true if the bird has collided with the pipe, false otherwise
     */
    public boolean isBirdPipeCollision(Bird bird, Pipe pipe) {
        // Check if the bird's x position is within the pipe's x boundaries
        if (bird.getYPosition() < pipe.getTopPipeHeight() || 
            bird.getYPosition() + bird.getHeight() > 400 - pipe.getBottomPipeHeight()) {
            
            // Check if the bird's x position is within the pipe's width
            if (bird.getYPosition() + bird.getWidth() > pipe.getXPosition() && 
                bird.getYPosition() < pipe.getXPosition() + pipe.getPipeWidth()) {
                return true;
            }
        }
        return false;
    }
}