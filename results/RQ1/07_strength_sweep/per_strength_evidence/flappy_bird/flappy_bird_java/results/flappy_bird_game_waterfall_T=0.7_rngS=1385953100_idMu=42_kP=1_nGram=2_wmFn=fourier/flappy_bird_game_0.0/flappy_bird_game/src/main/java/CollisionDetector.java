/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default game window width */
    private static final int GAME_WINDOW_WIDTH = 400;
    
    /** Default game window height */
    private static final int GAME_WINDOW_HEIGHT = 400;
    
    /** Width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position
        int pipeX = pipe.getXPosition();
        int topPipeY = pipe.getTopPipeY();
        int bottomPipeY = pipe.getBottomPipeY();
        
        // Check if bird's x position is within pipe's x range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird collides with top pipe
            if (birdY < topPipeY + PIPE_WIDTH) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > bottomPipeY) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY < 0 || birdY + BIRD_HEIGHT > GAME_WINDOW_HEIGHT) {
            return true;
        }
        
        return false;
    }
}