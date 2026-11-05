/**
 * Detects collisions between the bird and pipes or ground in the Flappy Bird game.
 * Implements pure collision rules without any environment dependencies.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int GAME_HEIGHT = 600;
    
    /** The width of the game window */
    private static final int GAME_WIDTH = 800;
    
    /** The height of the bird */
    private static final int BIRD_HEIGHT = 40;
    
    /** The width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = GAME_HEIGHT - 20;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        double birdX = 100; // Fixed x position for the bird as per typical Flappy Bird setup
        double birdY = bird.getYPosition();
        
        double pipeX = pipe.getXPosition();
        double pipeTopHeight = pipe.getTopPipeHeight();
        double pipeBottomHeight = pipe.getBottomPipeHeight();
        double pipeWidth = pipe.getPipeWidth();
        
        // Check if bird is within the pipe's horizontal range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY < pipeTopHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > GROUND_LEVEL - pipeBottomHeight) {
                return true;
            }
        }
        
        // Check if bird hits the ground
        if (birdY + BIRD_HEIGHT > GROUND_LEVEL) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}