/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Constructor for Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION.x, DEFAULT_POSITION.y);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The new position is randomly selected within the map boundaries.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        // Generate a random position within the map bounds
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure we don't generate food at the same position as the snake
        java.awt.Point newPosition;
        do {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            newPosition = new java.awt.Point(x, y);
        } while (isPositionOccupied(newPosition, map));
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * This prevents food from being generated on top of the snake.
     *
     * @param position The position to check
     * @param map The game map containing snake information
     * @return true if the position is occupied, false otherwise
     */
    private boolean isPositionOccupied(java.awt.Point position, Map map) {
        if (map == null || position == null) {
            return false;
        }
        
        // Get snake body positions
        java.util.List<java.awt.Point> snakeBody = map.getSnakeBody();
        
        // Check if any part of the snake occupies this position
        for (java.awt.Point segment : snakeBody) {
            if (segment.equals(position)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Consumes the food item.
     * In this implementation, this method simply returns the food's position.
     * The actual consumption logic is handled in the Game class.
     *
     * @return The position of the consumed food
     */
    public java.awt.Point consume() {
        return new java.awt.Point(this.position.x, this.position.y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(this.position.x, this.position.y);
    }
}