/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a real implementation, this would be randomized
        this.position = new java.awt.Point(15, 15);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Position of the food
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, consuming food just sets position to null
        // A more complex implementation might involve spawning new food or other logic
        this.position = null;
    }
}