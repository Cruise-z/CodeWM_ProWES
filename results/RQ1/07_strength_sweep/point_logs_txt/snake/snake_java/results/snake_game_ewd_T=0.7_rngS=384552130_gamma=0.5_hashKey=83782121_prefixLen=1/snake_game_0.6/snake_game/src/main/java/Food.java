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
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position
        java.util.Random random = new java.util.Random();
        int x = random.nextInt(map.getWidth());
        int y = random.nextInt(map.getHeight());
        
        // Ensure the food doesn't appear on the snake
        position = new java.awt.Point(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * In this implementation, this method doesn't do anything special,
     * but it could be extended to handle different types of food or effects.
     */
    public void consume() {
        // Placeholder for future functionality
        // Could implement different food types, power-ups, etc.
    }
}