/**
 * Detects collisions between the bird and pipes or ground/celling in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** Height of the game window */
    private static final int GAME_WINDOW_HEIGHT = 600;
    /** Width of the game window */
    private static final int GAME_WINDOW_WIDTH = 400;
    /** Ground level position */
    private static final int GROUND_LEVEL = 550;
    /** Ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if there is a collision between the bird and pipes or boundaries.
     * 
     * @param bird the bird object to check collision for
     * @param pipe the pipe object to check collision against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() >= GROUND_LEVEL || bird.getYPosition() <= CEILING_LEVEL) {
            return true;
        }
        
        // Check if bird hits the pipe
        // Bird's hitbox coordinates
        int birdLeft = bird.getXPosition();
        int birdRight = bird.getXPosition() + 20; // Assuming bird width is 20
        int birdTop = bird.getYPosition();
        int birdBottom = bird.getYPosition() + 20; // Assuming bird height is 20
        
        // Pipe hitbox coordinates
        int pipeLeft = pipe.getXPosition();
        int pipeRight = pipe.getXPosition() + pipe.getPipeWidth();
        int pipeTopHeight = pipe.getTopPipeHeight();
        int pipeBottomY = pipeTopHeight + pipe.getGapSize();
        int pipeBottomHeight = pipe.getBottomPipeHeight();
        
        // Check collision with top pipe
        if (birdRight > pipeLeft && birdLeft < pipeRight &&
            birdBottom > 0 && birdTop < pipeTopHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdRight > pipeLeft && birdLeft < pipeRight &&
            birdTop < GAME_WINDOW_HEIGHT && birdBottom > pipeBottomY) {
            return true;
        }
        
        return false;
    }
}