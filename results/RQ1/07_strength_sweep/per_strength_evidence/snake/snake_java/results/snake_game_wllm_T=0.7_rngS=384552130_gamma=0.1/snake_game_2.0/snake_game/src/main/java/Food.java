/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions on the game map
 * and provides functionality to consume the food.
 */
public class Food {
    /** The current position of the food on the game map */
    private java.awt.Point position;
    
    /** The default value for food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new random position for the food on the given map.
     * The position is guaranteed to not overlap with the snake's current segments.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            newPosition = new java.awt.Point(x, y);
            
            // Check if the new position is valid (not on snake)
            validPosition = !map.isSnakeAtPosition(newPosition);
        } while (!validPosition);
        
        // Set the new position
        this.position = newPosition;
    }
    
    /**
     * Consumes the food by moving it to a new random position.
     * This method is called when the snake eats the food.
     *
     * @param map The game map where food should be regenerated
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The current position of the food
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}