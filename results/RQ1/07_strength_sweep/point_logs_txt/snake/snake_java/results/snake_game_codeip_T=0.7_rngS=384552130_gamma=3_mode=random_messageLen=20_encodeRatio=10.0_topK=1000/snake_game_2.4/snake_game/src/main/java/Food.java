/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;
    
    /**
     * Default constructor for Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        boolean validPosition = false;
        int x = 0;
        int y = 0;
        
        // Keep generating until we find a valid position
        while (!validPosition) {
            x = random.nextInt(map.getWidth());
            y = random.nextInt(map.getHeight());
            
            // Check if the position is not occupied by the snake
            validPosition = !isPositionOccupied(x, y, map);
        }
        
        position.setLocation(x, y);
    }
    
    /**
     * Checks if a given position is occupied by the snake's body.
     *
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @param map the game map containing snake information
     * @return true if the position is occupied, false otherwise
     */
    private boolean isPositionOccupied(int x, int y, Map map) {
        if (map == null) {
            return false;
        }
        
        // Check if the position matches the snake's head or body
        java.util.List<java.awt.Point> snakeBody = map.getSnake().getBody();
        for (java.awt.Point point : snakeBody) {
            if (point.x == x && point.y == y) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * In this implementation, it just marks the food as consumed.
     */
    public void consume() {
        // In a more complex implementation, this might reset the food state
        // For now, we just mark it as consumed by setting it to an invalid position
        position.setLocation(-1, -1);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
}