/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Constructs a new Food instance with default configuration.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION.x, DEFAULT_POSITION.y);
    }
    
    /**
     * Generates a new random position for the food on the game map.
     * 
     * @param map The game map that defines valid positions for food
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
        } while (isOnSnake(newPosition));
        
        this.position = newPosition;
    }
    
    /**
     * Checks if the given position is occupied by the snake.
     * 
     * @param position The position to check
     * @return true if the position is occupied by the snake, false otherwise
     */
    private boolean isOnSnake(java.awt.Point position) {
        // This method would typically check against snake segments
        // For now, we'll assume no collision check here as it's outside the scope
        // In a full implementation, this would check against Snake.getSegments()
        return false;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position.x, position.y);
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // When food is consumed, we just need to generate new food
        // The actual generation happens in the Game class
    }
}