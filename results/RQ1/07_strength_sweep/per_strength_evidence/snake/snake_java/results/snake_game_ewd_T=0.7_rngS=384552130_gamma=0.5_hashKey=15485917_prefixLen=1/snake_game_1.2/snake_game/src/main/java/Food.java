/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private static final java.util.Random RANDOM = new java.util.Random();

    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        if (map == null) {
            throw new IllegalArgumentException("Map cannot be null");
        }
        
        // Keep generating new positions until we find one that's not occupied
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = RANDOM.nextInt(map.getWidth());
            int y = RANDOM.nextInt(map.getHeight());
            
            // Check if this position is already occupied by the snake
            validPosition = !isOnSnake(x, y, map);
            
            // If position is valid, set it as food position
            if (validPosition) {
                position = new java.awt.Point(x, y);
            }
        }
    }
    
    /**
     * Checks if a given position overlaps with any part of the snake.
     *
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @param map the game map containing snake information
     * @return true if the position is occupied by the snake, false otherwise
     */
    private boolean isOnSnake(int x, int y, Map map) {
        // Get snake body segments
        java.util.List<java.awt.Point> snakeBody = map.getSnake().getBody();
        
        // Check if any segment occupies this position
        for (java.awt.Point segment : snakeBody) {
            if (segment.x == x && segment.y == y) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Gets the current position of the food.
     *
     * @return the food position as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}