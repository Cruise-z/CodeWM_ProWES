/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Width of the bird for collision calculations */
    private static final int BIRD_WIDTH = 30;
    /** Height of the bird for collision calculations */
    private static final int BIRD_HEIGHT = 30;
    /** Height of the game window */
    private static final int GAME_HEIGHT = 600;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird The bird object in the game
     * @param pipe The pipe object in the game
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + BIRD_HEIGHT >= GAME_HEIGHT) {
            return true;
        }
        
        // Check if bird collides with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + Pipe.PIPE_WIDTH &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check if bird collides with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + Pipe.PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > GAME_HEIGHT - bottomPipeHeight) {
            return true;
        }
        
        return false;
    }
}