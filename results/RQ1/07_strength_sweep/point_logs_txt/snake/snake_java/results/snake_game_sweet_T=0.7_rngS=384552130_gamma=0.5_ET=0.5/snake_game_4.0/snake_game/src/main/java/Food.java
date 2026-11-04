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
     * Generates a new position for the food on the game map.
     * The new position is randomly placed within the map boundaries
     * and avoids overlapping with the snake's current segments.
     * 
     * @param map The game map which defines the boundaries and collision areas
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the new position is not occupied by the snake
            validPosition = !isOverlappingWithSnake(newPosition, map);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Checks if the given position overlaps with any snake segment.
     * 
     * @param position The position to check
     * @param map The game map containing snake segments
     * @return true if the position overlaps with any snake segment, false otherwise
     */
    private boolean isOverlappingWithSnake(java.awt.Point position, Map map) {
        // Get all snake segments
        java.util.List<java.awt.Point> snakeSegments = map.getSnakeSegments();
        
        // Check if the position matches any snake segment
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
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position.x, position.y);
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     * 
     * @param map The game map which defines the boundaries and collision areas
     */
    public void consume(Map map) {
        generate(map);
    }
}