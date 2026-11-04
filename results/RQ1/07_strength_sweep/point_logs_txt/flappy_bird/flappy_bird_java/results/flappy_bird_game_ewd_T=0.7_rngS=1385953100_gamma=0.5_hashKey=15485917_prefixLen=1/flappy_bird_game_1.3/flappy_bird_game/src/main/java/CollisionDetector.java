/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** The width of the bird in pixels. */
    private static final int BIRD_WIDTH = 30;
    
    /** The height of the bird in pixels. */
    private static final int BIRD_HEIGHT = 30;
    
    /** The width of the pipes in pixels. */
    private static final int PIPE_WIDTH = 50;
    
    /** The gap between top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The height of the game window. */
    private static final int GAME_HEIGHT = 500;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird the bird object
     * @param pipes the list of pipes to check against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's position
        double birdX = 100; // Fixed x position for simplicity
        double birdY = bird.getYPosition();
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getXPosition();
            double topPipeBottomY = pipe.getTopPipeBottomY();
            double bottomPipeTopY = pipe.getBottomPipeTopY();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
                // Check if bird collides with top pipe
                if (birdY < topPipeBottomY) {
                    return true;
                }
                
                // Check if bird collides with bottom pipe
                if (birdY + BIRD_HEIGHT > bottomPipeTopY) {
                    return true;
                }
            }
        }
        
        // Check collision with ground or ceiling
        if (birdY < 0 || birdY + BIRD_HEIGHT > GAME_HEIGHT) {
            return true;
        }
        
        return false;
    }
}