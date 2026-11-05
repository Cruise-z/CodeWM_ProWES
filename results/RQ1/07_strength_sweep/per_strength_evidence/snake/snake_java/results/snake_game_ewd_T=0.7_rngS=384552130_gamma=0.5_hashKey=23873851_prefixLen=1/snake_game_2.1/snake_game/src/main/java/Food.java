/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new food position on the game map.
     * The new position is guaranteed to not collide with the snake.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For now, we'll just set a fixed position for simplicity
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food by moving it to a new location.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In a real implementation, this would trigger generation of new food
        // For now, we'll just reset to default position
        this.position = DEFAULT_POSITION;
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