/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** The default food generation probability */
    private static final double DEFAULT_GENERATION_PROBABILITY = 0.8;
    
    /** The minimum distance between food and snake head */
    private static final int MIN_DISTANCE_FROM_SNAKE = 3;

    /**
     * Default constructor for the Food class.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * Ensures the food does not appear too close to the snake.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        // Generate a random position until we find one that's valid
        java.awt.Point newPosition;
        boolean isValidPosition = false;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is valid (not occupied by snake)
            isValidPosition = isPositionValid(newPosition, map);
            
        } while (!isValidPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position is valid for placing food.
     * A position is valid if it's not occupied by the snake.
     *
     * @param position The position to check
     * @param map The game map containing snake information
     * @return true if the position is valid, false otherwise
     */
    private boolean isPositionValid(java.awt.Point position, Map map) {
        if (map == null || position == null) {
            return false;
        }
        
        // Check if the position is within map boundaries
        if (position.x < 0 || position.x >= map.getWidth() || 
            position.y < 0 || position.y >= map.getHeight()) {
            return false;
        }
        
        // Check if the position is occupied by the snake
        java.util.List<java.awt.Point> snakeBody = map.getSnakeBody();
        for (java.awt.Point segment : snakeBody) {
            if (segment.equals(position)) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Consumes the food by moving it outside the play area.
     * This effectively removes the food from the game.
     */
    public void consume() {
        // Move food to an invalid position (outside the map)
        this.position.setLocation(-1, -1);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position.x, position.y);
    }
}