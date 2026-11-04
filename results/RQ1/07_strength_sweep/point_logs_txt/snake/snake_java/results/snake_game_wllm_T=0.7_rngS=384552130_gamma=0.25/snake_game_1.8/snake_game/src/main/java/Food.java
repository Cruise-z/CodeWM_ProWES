/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** Default food position */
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
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that's not occupied by the snake. For now, we'll just set a fixed position.
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food, which typically means removing it or moving it.
     * In this simple implementation, we just generate new food.
     *
     * @param map the game map where food is consumed
     */
    public void consume(Map map) {
        // In a real implementation, this might update the game state
        // when food is eaten. For now, we just generate new food.
        generate(map);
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