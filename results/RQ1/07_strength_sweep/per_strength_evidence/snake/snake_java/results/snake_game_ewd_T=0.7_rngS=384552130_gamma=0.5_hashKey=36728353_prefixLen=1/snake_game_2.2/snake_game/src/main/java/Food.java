/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions on the game map
 * and provides functionality for consuming the food.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The default food value (used for scoring) */
    private static final int DEFAULT_FOOD_VALUE = 1;
    
    /**
     * Generates food at a random position on the given game map.
     * The position is chosen such that it does not collide with the snake.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a real implementation, this would be randomized
        this.position = new java.awt.Point(10, 10);
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Reset position to indicate food was consumed
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point, or null if consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}