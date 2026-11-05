/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption logic.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    // Default food position (initially null until generated)
    private static final java.awt.Point DEFAULT_POSITION = null;

    /**
     * Default constructor initializes the food with default values.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }

    /**
     * Generates food at a random position on the game map.
     * The position is chosen such that it doesn't overlap with the snake's body.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        // For simplicity, we'll just set a fixed position here
        this.position = new java.awt.Point(5, 5);
    }

    /**
     * Consumes the food by removing it from the game map.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Mark food as consumed (set position to null or invalid)
        this.position = null;
    }

    /**
     * Gets the current position of the food.
     *
     * @return Point representing the food position, or null if food is consumed
     */
    public java.awt.Point getPosition() {
        return position;
    }
}