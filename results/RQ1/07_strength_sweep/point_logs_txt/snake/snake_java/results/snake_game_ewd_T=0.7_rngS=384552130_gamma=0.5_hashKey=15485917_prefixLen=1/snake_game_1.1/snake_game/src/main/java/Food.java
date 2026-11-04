/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** The default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Constructor for the Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is valid (not occupied by snake)
            validPosition = true;
            for (java.awt.Point segment : map.getSnakeBody()) {
                if (segment.equals(newPosition)) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition);
        
        // Set the new position
        this.position = newPosition;
    }

    /**
     * Consumes the food item.
     * This method is called when the snake eats the food.
     * In this implementation, it just resets the position to the default.
     * The actual removal happens in the Game class.
     */
    public void consume() {
        // Reset to default position (this is a simple implementation)
        this.position = DEFAULT_POSITION;
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}