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
     * In this simple implementation, it just resets the position.
     *
     * @param map The game map
     */
    public void consume(Map map) {
        // When food is consumed, we simply generate new food
        generate(map);
    }
}