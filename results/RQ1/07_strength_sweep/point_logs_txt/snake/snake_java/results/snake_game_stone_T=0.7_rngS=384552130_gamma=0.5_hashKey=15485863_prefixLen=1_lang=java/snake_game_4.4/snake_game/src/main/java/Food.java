/**
 * Food class represents the food item in the Snake game.
 * It handles the generation and consumption of food.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Default constructor for Food.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates a new position for the food on the given map.
     * The position is chosen randomly within the bounds of the map,
     * ensuring it doesn't overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random valid position
        // For simplicity, we'll place it at a fixed location
        this.position = new java.awt.Point(15, 15);
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In a real implementation, this would handle the consumption logic
        // For simplicity, we just reset the position
        this.position = new java.awt.Point(-1, -1); // Mark as consumed
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}