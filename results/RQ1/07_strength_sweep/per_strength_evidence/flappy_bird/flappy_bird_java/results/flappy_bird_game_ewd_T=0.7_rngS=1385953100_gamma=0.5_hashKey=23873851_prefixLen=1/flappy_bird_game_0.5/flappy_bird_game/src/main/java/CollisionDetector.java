/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap size between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** Screen height for boundary checking */
    private static final int SCREEN_HEIGHT = 400;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check collision with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > SCREEN_HEIGHT - bottomPipeHeight) {
            return true;
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + BIRD_HEIGHT >= SCREEN_HEIGHT) {
            return true;
        }
        
        return false;
    }
}