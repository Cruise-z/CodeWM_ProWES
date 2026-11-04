/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food at random positions and provides access to its position.
 */
public class Food {
    /** The current position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for placing food at random locations */
    private static final java.util.Random RANDOM = new java.util.Random();

    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The new position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = RANDOM.nextInt(map.getWidth());
            int y = RANDOM.nextInt(map.getHeight());
            
            // Check if this position is not occupied by the snake
            validPosition = !map.isOccupied(x, y);
            
            // Also ensure it's not at the snake's initial position
            if (validPosition && map.isInitialSnakePosition(x, y)) {
                validPosition = false;
            }
        }
        
        // Set the new food position
        position.setLocation(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}