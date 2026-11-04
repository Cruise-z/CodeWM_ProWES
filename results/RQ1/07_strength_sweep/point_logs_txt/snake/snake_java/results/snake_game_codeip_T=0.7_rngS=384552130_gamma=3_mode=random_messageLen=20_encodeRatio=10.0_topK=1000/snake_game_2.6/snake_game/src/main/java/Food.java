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
     * Default constructor for Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure we don't place food on snake
        java.awt.Point newPosition;
        do {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            newPosition = new java.awt.Point(x, y);
        } while (isOnSnake(newPosition, map));
        
        this.position = newPosition;
    }
    
    /**
     * Checks if the given position is occupied by the snake.
     * 
     * @param position the position to check
     * @param map the game map containing snake information
     * @return true if position is occupied by snake, false otherwise
     */
    private boolean isOnSnake(java.awt.Point position, Map map) {
        // Get snake body parts
        java.util.List<java.awt.Point> snakeBody = map.getSnake().getBody();
        
        // Check if any part of snake occupies this position
        for (java.awt.Point bodyPart : snakeBody) {
            if (bodyPart.equals(position)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Consumes the food, typically called when snake eats it.
     */
    public void consume() {
        // In a simple implementation, we just mark food as consumed
        // In a more complex version, we might reset or prepare for next generation
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position);
    }
}