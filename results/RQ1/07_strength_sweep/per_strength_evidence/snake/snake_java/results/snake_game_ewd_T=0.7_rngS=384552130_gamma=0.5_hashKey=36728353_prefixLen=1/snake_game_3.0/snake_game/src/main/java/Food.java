/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The default position for food generation */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }

    /**
     * Generates food at a random position on the map.
     * 
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        // For simplicity, we'll use a fixed position in this basic implementation
        this.position = DEFAULT_POSITION;
    }

    /**
     * Consumes the food when the snake eats it.
     * In this basic implementation, it simply resets the position.
     */
    public void consume() {
        // In a more complex implementation, this might trigger some visual effect
        // For now, we just reset the position to default
        this.position = DEFAULT_POSITION;
    }

    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }
}