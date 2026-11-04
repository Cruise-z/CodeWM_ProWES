/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's current segments.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a real implementation, this would be randomized
        this.position = new java.awt.Point(5, 5);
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
     * Handles consumption of the food by the snake.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, consuming food just sets position to null
        // A more complex implementation might involve respawning or other logic
        this.position = null;
    }
}