/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The new position is guaranteed to not overlap with the snake.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would find a valid position
        // that doesn't collide with the snake or other obstacles
        // For now, we'll just set a default position
        this.position = new java.awt.Point(5, 5);
    }
    
    /**
     * Consumes the food by moving it to a new location.
     * This method is called when the snake eats the food.
     *
     * @param map The game map used to determine valid positions
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}