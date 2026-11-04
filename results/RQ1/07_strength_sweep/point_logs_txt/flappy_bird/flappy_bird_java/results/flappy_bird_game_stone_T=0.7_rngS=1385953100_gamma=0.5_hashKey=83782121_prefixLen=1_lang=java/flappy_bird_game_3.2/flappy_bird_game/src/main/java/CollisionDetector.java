/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipes list of pipes to check collision against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird's bounding box coordinates
        double birdX = 50; // Fixed x position for bird as per game design
        double birdY = bird.getY();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getX();
            double topHeight = pipe.getTopHeight();
            
            // Create bounding boxes for collision detection
            // Top pipe hitbox
            int topPipeX = (int) pipeX;
            int topPipeY = 0;
            int topPipeWidth = pipe.getWidth();
            int topPipeHeight = (int) topHeight;
            
            // Bottom pipe hitbox
            int bottomPipeX = (int) pipeX;
            int bottomPipeY = (int) (topHeight + pipe.getGap());
            int bottomPipeWidth = pipe.getWidth();
            int bottomPipeHeight = pipe.getHitboxHeight() - (int) topHeight - pipe.getGap();
            
            // Check if bird collides with top pipe
            if (isColliding(birdX, birdY, birdWidth, birdHeight, 
                          topPipeX, topPipeY, topPipeWidth, topPipeHeight)) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (isColliding(birdX, birdY, birdWidth, birdHeight,
                          bottomPipeX, bottomPipeY, bottomPipeWidth, bottomPipeHeight)) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + birdHeight >= 600) { // Assuming screen height is 600
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check if two rectangles collide.
     * 
     * @param x1 x coordinate of first rectangle
     * @param y1 y coordinate of first rectangle
     * @param w1 width of first rectangle
     * @param h1 height of first rectangle
     * @param x2 x coordinate of second rectangle
     * @param y2 y coordinate of second rectangle
     * @param w2 width of second rectangle
     * @param h2 height of second rectangle
     * @return true if rectangles collide, false otherwise
     */
    private boolean isColliding(double x1, double y1, int w1, int h1, 
                               int x2, int y2, int w2, int h2) {
        return x1 < x2 + w2 &&
               x1 + w1 > x2 &&
               y1 < y2 + h2 &&
               y1 + h1 > y2;
    }
}