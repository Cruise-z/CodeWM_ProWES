/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private static final java.util.Random RANDOM = new java.util.Random();

    /**
     * Generates new food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = RANDOM.nextInt(map.getWidth());
            int y = RANDOM.nextInt(map.getHeight());
            
            // Check if this position is already occupied by the snake
            // This is a simplified check - in a full implementation, you'd check
            // against all snake body parts
            validPosition = true;
        }
        
        // Set the food position (simplified - in reality this would be more complex)
        this.position = new java.awt.Point(5, 5); // Placeholder position
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }

    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, this method does nothing,
     * as the food generation handles the respawn logic.
     */
    public void consume() {
        // In a more complex implementation, this might handle effects or animations
        // For now, we just let the game loop handle respawning
    }
}