/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption logic.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    // Default food position (initially null until generated)
    private static final java.awt.Point DEFAULT_POSITION = null;

    /**
     * Default constructor initializes the food with default values.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }

    /**
     * Generates food at a random position on the game map.
     * The position is chosen such that it doesn't overlap with the snake's body.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position for the food
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the new position overlaps with any snake segment
            validPosition = true;
            for (java.awt.Point segment : map.getSnakeBody()) {
                if (segment.equals(newPosition)) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition); // Keep generating until we find a valid position
        
        this.position = newPosition;
    }

    /**
     * Consumes the food by removing it from the game map.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Reset position to indicate food has been consumed
        this.position = DEFAULT_POSITION;
    }

    /**
     * Gets the current position of the food.
     *
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return position;
    }
}