/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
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
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is valid (not occupied by snake)
            validPosition = !map.isOccupiedBySnake(newPosition);
        } while (!validPosition);
        
        // Set the new position
        this.position = newPosition;
    }

    /**
     * Consumes the food item.
     * This method is called when the snake eats the food.
     * In this implementation, it just resets the position to default.
     * Note: The actual generation of new food is handled by the Game class.
     */
    public void consume() {
        // In a more complex implementation, this might trigger some animation
        // or sound effect, but for now we simply reset to default position
        this.position = DEFAULT_POSITION;
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }
}