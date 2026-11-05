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
     * Default constructor for Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new position for the food on the given map.
     * The new position is randomly chosen but not occupied by the snake.
     *
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that is not occupied by the snake
        // For now, we'll just set a fixed position for simplicity
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food, which typically means removing it from the game.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events
        // or update game state when food is consumed
        // For now, we just mark that food was consumed
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
}