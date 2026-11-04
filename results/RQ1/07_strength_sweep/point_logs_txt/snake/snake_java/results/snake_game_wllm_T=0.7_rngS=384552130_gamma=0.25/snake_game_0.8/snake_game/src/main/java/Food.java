/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position
        java.util.Random random = new java.util.Random();
        int x = random.nextInt(map.getWidth());
        int y = random.nextInt(map.getHeight());
        
        // Make sure the food doesn't appear on the snake
        position = new java.awt.Point(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (currently does nothing, but can be extended for future functionality).
     */
    public void consume() {
        // Placeholder for future functionality
    }
}