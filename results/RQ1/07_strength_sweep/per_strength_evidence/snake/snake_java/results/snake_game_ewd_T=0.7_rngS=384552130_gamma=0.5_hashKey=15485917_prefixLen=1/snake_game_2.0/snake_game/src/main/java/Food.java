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
     * The position is chosen to avoid overlapping with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if this position is valid (not occupied by snake)
            validPosition = !isOccupiedBySnake(newPosition);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Checks if a given position is occupied by the snake's body.
     *
     * @param position the position to check
     * @return true if the position is occupied by the snake, false otherwise
     */
    private boolean isOccupiedBySnake(java.awt.Point position) {
        // This method would typically check against the snake's body segments
        // Since we don't have direct access to snake body in this class,
        // we'll leave this as a placeholder for now
        // In a real implementation, this would check against the snake's body list
        return false;
    }

    /**
     * Consumes the food, which is called when the snake eats it.
     * This method is currently a placeholder as consuming food is handled in the Game class.
     */
    public void consume() {
        // Food consumption is handled in the Game class when snake eats food
        // This method could be used for future expansion or cleanup
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}