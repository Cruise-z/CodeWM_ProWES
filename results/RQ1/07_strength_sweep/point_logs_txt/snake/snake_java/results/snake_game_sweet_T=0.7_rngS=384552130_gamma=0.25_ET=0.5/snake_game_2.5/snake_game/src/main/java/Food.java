/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food */
    private java.awt.Point position;
    
    /** The default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new food position on the map.
     * The new position is randomly chosen but not occupied by the snake.
     *
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that is not occupied by the snake. For simplicity, we'll just
        // set a fixed position here.
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * In this simple implementation, we just mark the food as consumed
     * by resetting its position.
     */
    public void consume() {
        // Reset position to default when consumed
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}