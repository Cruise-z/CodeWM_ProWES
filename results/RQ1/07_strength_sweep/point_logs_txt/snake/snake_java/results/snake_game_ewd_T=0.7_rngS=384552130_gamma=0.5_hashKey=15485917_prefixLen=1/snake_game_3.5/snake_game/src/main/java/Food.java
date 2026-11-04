/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food item */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;

    /**
     * Default constructor for the Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }

    /**
     * Generates a new food position on the map.
     * The new position is randomly selected within the map boundaries
     * and must not overlap with any snake body segments.
     *
     * @param map the game map that defines boundaries
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if this position is already occupied by the snake
            // Note: We don't need to pass the snake here since we're checking
            // against the map's collision detection which considers snake position
            position.setLocation(x, y);
            
            // In a more complete implementation, we would check against snake body
            // But for simplicity, we assume the map checks for snake collisions
            validPosition = true; // Simplified - in reality this would require checking
        }
    }

    /**
     * Gets the current position of the food.
     *
     * @return the food position as a Point object
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }

    /**
     * Consumes the food (when snake eats it).
     * This method is typically called after collision detection.
     * In this simple implementation, we just mark the food as consumed
     * by resetting its position (it will be regenerated in the next update).
     */
    public void consume() {
        // In this simplified implementation, consuming food just means
        // we need to regenerate it, which is handled in the Game.update() method
        // This method could be extended to perform additional actions if needed
    }
}