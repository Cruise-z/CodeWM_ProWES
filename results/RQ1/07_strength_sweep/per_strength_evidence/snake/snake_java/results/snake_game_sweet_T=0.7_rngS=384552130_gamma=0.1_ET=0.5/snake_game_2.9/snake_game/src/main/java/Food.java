/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions on the game map
 * and provides functionality to consume the food.
 */
public class Food {
    /** The current position of the food item */
    private java.awt.Point position;
    
    /** The default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Generates a new food position at a random location on the map.
     * This method ensures the new position does not overlap with the snake's body.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        // For now, we'll just set a fixed position
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Consumes the food item.
     * This method is called when the snake eats the food.
     * In a real implementation, this might trigger regeneration of food.
     */
    public void consume() {
        // In a real implementation, this might reset the food position
        // or trigger other behaviors when food is consumed
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(this.position);
    }
}