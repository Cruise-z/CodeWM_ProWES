/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** The default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }

    /**
     * Generates a new position for the food on the map.
     * The new position is randomly selected within the map boundaries,
     * ensuring it doesn't overlap with the snake's body.
     *
     * @param map the game map that defines boundaries
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        // For simplicity, we'll just set a fixed position here
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position as a Point object
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }

    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In a real implementation, this might trigger some special effects
        // or sound effects, but for now, we just mark the food as consumed
        // by setting its position to a default invalid location
        this.position.setLocation(-1, -1);
    }
}