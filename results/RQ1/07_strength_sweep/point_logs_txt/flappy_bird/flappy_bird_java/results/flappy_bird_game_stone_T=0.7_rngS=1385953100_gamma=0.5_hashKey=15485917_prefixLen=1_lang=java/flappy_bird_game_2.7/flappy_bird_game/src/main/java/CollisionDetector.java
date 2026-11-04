/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int GAME_WINDOW_HEIGHT = 600;
    
    /** The width of the game window */
    private static final int GAME_WINDOW_WIDTH = 400;
    
    /** The radius of the bird (approximated as a circle) */
    private static final double BIRD_RADIUS = 20.0;
    
    /** The padding around the pipe for collision detection */
    private static final double PIPE_COLLISION_PADDING = 5.0;

    /**
     * Detects if the bird has collided with a pipe or the ground/ceiling.
     * 
     * @param bird the bird object to check for collisions
     * @param pipe the pipe object to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() - BIRD_RADIUS <= 0 || 
            bird.getYPosition() + BIRD_RADIUS >= GAME_WINDOW_HEIGHT) {
            return true;
        }
        
        // Check if bird hits the pipe
        double birdX = 100; // Assuming bird starts at x=100
        double birdY = bird.getYPosition();
        
        // Get pipe dimensions
        double pipeX = pipe.getXPosition();
        double topPipeHeight = pipe.getTopPipeHeight();
        double bottomPipeY = pipe.getBottomPipeYPosition();
        double pipeWidth = pipe.getPipeWidth();
        
        // Check collision with top pipe
        if (birdX + BIRD_RADIUS > pipeX && 
            birdX - BIRD_RADIUS < pipeX + pipeWidth &&
            birdY - BIRD_RADIUS < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_RADIUS > pipeX && 
            birdX - BIRD_RADIUS < pipeX + pipeWidth &&
            birdY + BIRD_RADIUS > bottomPipeY) {
            return true;
        }
        
        return false;
    }
}