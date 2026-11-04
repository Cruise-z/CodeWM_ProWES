/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /** Default gap size between pipes */
    private static final int GAP_SIZE = 150;
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /** Default bird width */
    private static final int BIRD_WIDTH = 30;
    
    /** Default bird height */
    private static final int BIRD_HEIGHT = 30;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird coordinates and dimensions
        int birdX = bird.getX();
        int birdY = bird.getY();
        
        // Get pipe coordinates and dimensions
        int pipeX = pipe.getX();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is outside the game boundaries
        if (birdY <= 0 || birdY >= GAME_HEIGHT - BIRD_HEIGHT) {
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
            birdY + BIRD_HEIGHT > GAME_HEIGHT - bottomPipeHeight) {
            return true;
        }
        
        return false;
    }
}