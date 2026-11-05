/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default gap size between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default screen height */
    private static final int SCREEN_HEIGHT = 500;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is outside the screen vertically
        if (birdY < 0 || birdY + BIRD_HEIGHT > SCREEN_HEIGHT) {
            return true;
        }
        
        // Check if bird collides with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check if bird collides with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH && 
            birdY + BIRD_HEIGHT > SCREEN_HEIGHT - bottomPipeHeight) {
            return true;
        }
        
        return false;
    }
}