/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * The position is chosen randomly within the map boundaries,
     * ensuring it doesn't overlap with the snake's current position.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        if (map == null) {
            return;
        }
        
        // Generate a random position until we find one that doesn't collide with the snake
        java.awt.Point newPosition;
        boolean validPosition = false;
        
        do {
            // Generate random coordinates within map bounds
            int maxX = map.getWidth() - 1;
            int maxY = map.getHeight() - 1;
            int x = (int) (Math.random() * (maxX + 1));
            int y = (int) (Math.random() * (maxY + 1));
            newPosition = new java.awt.Point(x, y);
            
            // Check if the new position is valid (not occupied by snake)
            validPosition = !isPositionOccupied(newPosition, map);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position is currently occupied by the snake.
     *
     * @param position The position to check
     * @param map The game map containing snake information
     * @return true if the position is occupied, false otherwise
     */
    private boolean isPositionOccupied(java.awt.Point position, Map map) {
        if (map == null || position == null) {
            return false;
        }
        
        // Check if the position matches any part of the snake
        for (java.awt.Point part : map.getSnakeParts()) {
            if (part.equals(position)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Consumes the food by moving it to a new location.
     * This method is called when the snake eats the food.
     *
     * @param map The game map used to determine new food position
     */
    public void consume(Map map) {
        generate(map);
    }
}