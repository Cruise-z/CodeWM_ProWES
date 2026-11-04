/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird's hitbox coordinates
        double birdLeft = 0; // Bird is always at x=0 for simplicity in this context
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getY();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's hitbox coordinates
        double pipeLeft = pipe.getX();
        double pipeRight = pipeLeft + pipe.getWidth();
        double pipeTop = 0;
        double pipeBottom = pipe.getTopHeight();
        
        // Check if bird's hitbox intersects with top pipe hitbox
        if (birdRight > pipeLeft && birdLeft < pipeRight &&
            birdBottom > pipeTop && birdTop < pipeBottom) {
            return true;
        }
        
        // Calculate bottom pipe's hitbox
        double bottomPipeTop = pipe.getTopHeight() + pipe.getGap();
        double bottomPipeBottom = bottomPipeTop + pipe.getHitboxHeight();
        
        // Check if bird's hitbox intersects with bottom pipe hitbox
        if (birdRight > pipeLeft && birdLeft < pipeRight &&
            birdBottom > bottomPipeTop && birdTop < bottomPipeBottom) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the bird has collided with the ground or ceiling.
     * 
     * @param bird the bird object
     * @param screenHeight the height of the game screen
     * @return true if collision with ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird, int screenHeight) {
        // Check if bird hits the ground
        if (bird.getY() + bird.getHeight() >= screenHeight) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (bird.getY() <= 0) {
            return true;
        }
        
        return false;
    }
}