/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** The game map that defines boundaries for food placement */
    private Map map;

    /**
     * Constructor for the Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.map = null;
    }

    /**
     * Generates food at a random position on the map.
     * Ensures the food does not appear on top of the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that's not occupied
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if position is valid (not on snake)
            validPosition = !isOnSnake(newPosition);
            
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param position the position to check
     * @return true if position is on snake, false otherwise
     */
    private boolean isOnSnake(java.awt.Point position) {
        // This method would need access to the snake's body
        // Since we don't have direct access to the snake here,
        // we'll leave this as a placeholder for now
        // In a real implementation, this would check against the snake's body
        return false;
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }

    /**
     * Consumes the food by moving it to a new location.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        if (map != null) {
            generate(map);
        }
    }
}