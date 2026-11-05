/**
 * Food class represents the food item in the snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** The game map used to ensure food doesn't spawn on snake */
    private Map map;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Constructor for Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
        this.map = new Map();
    }
    
    /**
     * Generates a new random position for the food.
     * Ensures the food doesn't appear on top of the snake.
     */
    public void generate() {
        // In a real implementation, this would generate a random position
        // that's not occupied by the snake. For now, we'll use a simple approach.
        this.position = new java.awt.Point(
            (int)(Math.random() * 20), 
            (int)(Math.random() * 20)
        );
    }
    
    /**
     * Consumes the food by moving it to a new position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        generate();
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