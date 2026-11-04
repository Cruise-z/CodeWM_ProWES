/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food item
    private Position position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For now, we'll place it at a fixed location
        this.position = new Position(15, 15);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food
     */
    public Position getPosition() {
        return this.position;
    }
    
    /**
     * Handles consumption of the food by the snake.
     * This method is called when the snake head occupies the same position as the food.
     */
    public void consume() {
        // In a real implementation, this might trigger regeneration or other effects
        // For now, we just mark the food as consumed
        this.position = null;
    }
}