/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with the snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the new position collides with any part of the snake
            validPosition = !map.checkCollisionWithSnake(newPosition);
        } while (!validPosition);
        
        // Set the food position
        this.position = newPosition;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Consumes the food (called when snake eats it).
     * In this implementation, we simply mark the food as consumed
     * by setting its position to null.
     * Note: In a more complex implementation, this might trigger regeneration.
     */
    public void consume() {
        this.position = null;
    }
}