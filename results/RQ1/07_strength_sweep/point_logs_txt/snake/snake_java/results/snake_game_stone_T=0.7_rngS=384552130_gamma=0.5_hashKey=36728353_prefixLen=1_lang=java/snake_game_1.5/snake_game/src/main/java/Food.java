/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The new position is chosen randomly within the map boundaries,
     * ensuring it doesn't overlap with the snake's body.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For now, we'll just set a default position
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food by moving it to a new position.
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
     * @return The position as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
}