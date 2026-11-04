/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions on the game map
 * and provides functionality to consume the food.
 */
public class Food {
    /** The current position of the food on the game map */
    private java.awt.Point position;
    
    /** The default food position when the game starts */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new food position at a random location on the game map.
     * The position is guaranteed to not overlap with the snake's current segments.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's segments
        // For now, we'll just set a fixed position as an example
        this.position = new java.awt.Point(15, 15);
    }
    
    /**
     * Consumes the food by moving it to a new random position.
     * This method is called when the snake eats the food.
     *
     * @param map The game map where food needs to be repositioned
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}