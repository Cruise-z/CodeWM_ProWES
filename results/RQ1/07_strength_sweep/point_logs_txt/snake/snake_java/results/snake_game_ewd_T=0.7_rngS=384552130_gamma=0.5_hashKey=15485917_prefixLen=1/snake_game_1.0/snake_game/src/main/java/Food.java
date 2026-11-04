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
        
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = RANDOM.nextInt(map.getWidth());
            int y = RANDOM.nextInt(map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if position is valid (not on snake)
            validPosition = !isOnSnake(newPosition, map);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position overlaps with any snake segment.
     *
     * @param position the position to check
     * @param map the game map containing snake data
     * @return true if position is on snake, false otherwise
     */
    private boolean isOnSnake(java.awt.Point position, Map map) {
        if (map == null || position == null) {
            return false;
        }
        
        java.util.List<java.awt.Point> snakeBody = map.getSnakeBody();
        if (snakeBody == null) {
            return false;
        }
        
        for (java.awt.Point segment : snakeBody) {
            if (segment != null && segment.equals(position)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the current position of the food.
     *
     * @return the food position as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
}