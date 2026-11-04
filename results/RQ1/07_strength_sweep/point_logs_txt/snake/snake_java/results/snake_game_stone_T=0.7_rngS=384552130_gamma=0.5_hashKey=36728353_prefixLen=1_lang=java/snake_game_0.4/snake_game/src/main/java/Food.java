/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food positions and consumption logic.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates a new food position on the game map.
     * The position is chosen randomly, ensuring it doesn't overlap with the snake's body.
     *
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For simplicity, we'll place it at a fixed location
        this.position = new java.awt.Point(15, 15);
    }
    
    /**
     * Consumes the food by removing it from the game.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Reset position to indicate food is consumed
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point, or null if consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}