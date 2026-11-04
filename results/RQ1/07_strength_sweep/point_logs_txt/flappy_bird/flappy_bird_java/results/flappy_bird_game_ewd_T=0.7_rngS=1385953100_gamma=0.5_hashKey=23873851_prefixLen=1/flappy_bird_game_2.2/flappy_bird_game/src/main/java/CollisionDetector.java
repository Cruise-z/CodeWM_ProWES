/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getX();
        int birdY = bird.getY();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getX();
        int topPipeY = pipe.getTopPipeY();
        int bottomPipeY = pipe.getBottomPipeY();
        int pipeWidth = pipe.getPipeWidth();
        int pipeHeight = pipe.getPipeHeight();
        
        // Check if bird's x position is within the pipe's x range
        boolean xCollision = (birdX + BIRD_WIDTH > pipeX) && (birdX < pipeX + pipeWidth);
        
        // Check if bird's y position collides with top pipe
        boolean topCollision = (birdY < topPipeY + pipeHeight);
        
        // Check if bird's y position collides with bottom pipe
        boolean bottomCollision = (birdY + BIRD_HEIGHT > bottomPipeY);
        
        // Return true if both x and y collisions occur
        return xCollision && (topCollision || bottomCollision);
    }
}