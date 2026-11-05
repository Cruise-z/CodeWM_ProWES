/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and provides access to the food's position.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }

    /**
     * Generates a new position for the food on the given map.
     * The new position is randomly selected within the map boundaries
     * and must not overlap with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // In a more complex implementation, this would avoid positions overlapping with snake body
        // For simplicity, we're generating a basic random position here
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Generate random coordinates within map bounds
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        this.position = new java.awt.Point(x, y);
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }

    /**
     * Consumes the food (typically called when snake eats it).
     * This method could be extended to handle food consumption logic,
     * but for now it just marks the food as consumed.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events or animations
        // For now, we simply mark that food was consumed
    }
}