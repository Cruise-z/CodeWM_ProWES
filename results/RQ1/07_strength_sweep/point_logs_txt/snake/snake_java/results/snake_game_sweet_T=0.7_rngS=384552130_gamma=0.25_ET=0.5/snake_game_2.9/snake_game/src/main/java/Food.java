/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food position */
    private java.util.Random random;
    
    /**
     * Default constructor initializes the food with a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }
    
    /**
     * Generates a new food position on the game map.
     * The position is randomly selected within the map boundaries,
     * ensuring it doesn't overlap with the snake's current position.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        // Get map dimensions
        int width = map.getWidth();
        int height = map.getHeight();
        
        // Keep generating until we find a non-overlapping position
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            
            // Create a temporary point for checking
            java.awt.Point newPosition = new java.awt.Point(x, y);
            
            // Check if this position overlaps with snake
            if (!isOverlappingWithSnake(newPosition, map)) {
                position = newPosition;
                validPosition = true;
            }
        }
    }
    
    /**
     * Checks if the given position overlaps with any snake segment.
     *
     * @param position The position to check
     * @param map The game map containing snake information
     * @return true if position overlaps with snake, false otherwise
     */
    private boolean isOverlappingWithSnake(java.awt.Point position, Map map) {
        if (map == null) {
            return false;
        }
        
        // Get snake segments from the map
        java.util.List<java.awt.Point> snakeSegments = map.getSnakeSegments();
        
        // Check each segment
        for (java.awt.Point segment : snakeSegments) {
            if (segment.equals(position)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Position is reset when generate() is called next
        position.setLocation(-1, -1); // Mark as consumed
    }
}