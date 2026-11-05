/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The game map that defines boundaries for food placement */
    private Map map;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a null position.
     */
    public Food() {
        this.position = null;
    }
    
    /**
     * Generates new food at a random position on the map.
     * The position is chosen such that it does not overlap with the snake.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with the snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is valid (not occupied by snake)
            validPosition = !isOccupiedBySnake(newPosition);
            
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param position The position to check
     * @return true if the position is occupied by the snake, false otherwise
     */
    private boolean isOccupiedBySnake(java.awt.Point position) {
        // Get the snake body
        java.util.List<java.awt.Point> snakeBody = map.getSnake().getBody();
        
        // Check if any part of the snake occupies this position
        for (java.awt.Point segment : snakeBody) {
            if (segment.equals(position)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Consumes the food by setting its position to null.
     * This indicates that the food has been eaten.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The food position as a Point object, or null if consumed
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}