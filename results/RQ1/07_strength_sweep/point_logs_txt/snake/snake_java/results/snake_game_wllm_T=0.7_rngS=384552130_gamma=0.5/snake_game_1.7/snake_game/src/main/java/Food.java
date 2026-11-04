/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** The default position for food generation */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure we don't place food at the same position as the snake
        java.awt.Point newPosition;
        do {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            newPosition = new java.awt.Point(x, y);
        } while (isPositionOccupied(map, newPosition));
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * 
     * @param map The game map
     * @param position The position to check
     * @return true if the position is occupied, false otherwise
     */
    private boolean isPositionOccupied(Map map, java.awt.Point position) {
        // Get the snake's body positions
        java.util.List<java.awt.Point> snakeBody = map.getSnake().getBody();
        
        // Check if any part of the snake occupies the given position
        for (java.awt.Point segment : snakeBody) {
            if (segment.equals(position)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Consumes the food item.
     * In this implementation, this method doesn't do anything special,
     * but it could be extended for more complex behavior.
     */
    public void consume() {
        // Placeholder for future implementation
        // Could include sound effects, animations, etc.
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position as a Point object
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(this.position);
    }
}