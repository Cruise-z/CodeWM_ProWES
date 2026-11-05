/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** The default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Constructor for the Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION.x, DEFAULT_POSITION.y);
    }

    /**
     * Generates a new position for the food on the map.
     * This method sets a random valid position for the food.
     *
     * @param map the game map to generate food position on
     */
    public void generate(Map map) {
        // In a more complex implementation, this would generate a random position
        // that doesn't collide with the snake's body
        this.position = new java.awt.Point(
            (int)(Math.random() * map.getWidth()), 
            (int)(Math.random() * map.getHeight())
        );
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }

    /**
     * Consumes the food.
     * This method is called when the snake eats the food.
     * In this simple implementation, it just resets the position.
     *
     * @param map the game map
     */
    public void consume(Map map) {
        generate(map);
    }
}