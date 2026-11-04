/**
 * Detects collisions between the bird and pipes or ground in the Flappy Bird game.
 * This class contains pure rules for collision detection without any side effects.
 */
public class CollisionDetector {
    
    /** The height of the game window. */
    private static final int GAME_HEIGHT = 400;
    
    /** The ground level position. */
    private static final int GROUND_LEVEL = 380;

    /**
     * Detects if there is a collision between the bird and any pipe or ground.
     * @param bird The bird object to check for collisions.
     * @param pipes The list of pipes to check for collisions.
     * @return true if a collision occurred, false otherwise.
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check if bird hits the ground
        if (bird.getYPosition() + bird.getHeight() >= GROUND_LEVEL) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (bird.getYPosition() <= 0) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            if (isBirdCollidingWithPipe(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the bird is colliding with a specific pipe.
     * @param bird The bird object.
     * @param pipe The pipe object to check against.
     * @return true if collision occurs, false otherwise.
     */
    private boolean isBirdCollidingWithPipe(Bird bird, Pipe pipe) {
        // Get bird's bounding box
        double birdLeft = 0; // Bird is always at x=0
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding boxes (top and bottom)
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipe.getXPosition() + Pipe.getPipeWidth();
        double pipeTopHeight = pipe.getTopHeight();
        double pipeBottomStartY = pipeTopHeight + Pipe.getPipeGap();
        double pipeBottomHeight = GAME_HEIGHT - pipeBottomStartY;
        
        // Top pipe collision
        if (pipeLeft < birdRight && 
            pipeRight > birdLeft && 
            birdTop < pipeTopHeight) {
            return true;
        }
        
        // Bottom pipe collision
        if (pipeLeft < birdRight && 
            pipeRight > birdLeft && 
            birdBottom > pipeBottomStartY) {
            return true;
        }
        
        return false;
    }
}