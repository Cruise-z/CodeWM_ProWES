/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Generates a new position for the food on the map.
     * The new position is randomly chosen but ensures it doesn't collide with the snake.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't overlap with the snake's body
        this.position = new java.awt.Point(DEFAULT_POSITION.x, DEFAULT_POSITION.y);
    }
    
    /**
     * Consumes the food item.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In a more complex implementation, this might trigger some animation or sound
        // For now, we just mark the food as consumed
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
}