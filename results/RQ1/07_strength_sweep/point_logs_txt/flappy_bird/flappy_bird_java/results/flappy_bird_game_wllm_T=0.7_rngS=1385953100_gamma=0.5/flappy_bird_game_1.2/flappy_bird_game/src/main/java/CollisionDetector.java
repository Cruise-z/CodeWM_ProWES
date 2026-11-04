/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /**
     * Detect collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30; // Assuming bird width is 30 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        
        // Top pipe collision check
        int topPipeY = pipe.getTopPipeY();
        int topPipeHeight = pipe.getTopPipeHeight();
        
        // Bottom pipe collision check
        int bottomPipeY = pipe.getBottomPipeY();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = birdX + birdWidth > pipeX && 
                                   birdX < pipeX + pipeWidth && 
                                   birdY < topPipeY + topPipeHeight;
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = birdX + birdWidth > pipeX && 
                                      birdX < pipeX + pipeWidth && 
                                      birdY + birdHeight > bottomPipeY;
        
        // Check if bird hits the ground or ceiling
        boolean groundCollision = birdY + birdHeight > GAME_HEIGHT;
        boolean ceilingCollision = birdY < 0;
        
        // Return true if any collision occurs
        return topPipeCollision || bottomPipeCollision || groundCollision || ceilingCollision;
    }
}