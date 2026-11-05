/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The game map where food is generated */
    private Map map;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a null position.
     */
    public Food() {
        this.position = null;
    }
    
    /**
     * Generates food at a random position on the map.
     * The position is chosen such that it does not overlap with the snake.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with the snake
        java.awt.Point newPosition;
        boolean validPosition = false;
        
        do {
            // Generate random coordinates within the map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is not occupied by the snake
            validPosition = !isSnakeOccupied(newPosition);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param position The position to check
     * @return true if the position is occupied by the snake, false otherwise
     */
    private boolean isSnakeOccupied(java.awt.Point position) {
        // Assuming there's a way to access the snake in the game context
        // For now, this method is a placeholder since we don't have direct access to snake here
        // In a real implementation, this would check against snake body positions
        return false;
    }
    
    /**
     * Consumes the food by setting its position to null.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
}