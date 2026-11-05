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
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * This method ensures the new position does not collide with the snake.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within the map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the new position collides with any snake segment
            validPosition = !map.isCollisionWithSnake(newPosition);
        } while (!validPosition);
        
        // Set the new position
        this.position = newPosition;
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * In this implementation, we simply mark the food as consumed
     * by setting its position to a default invalid location.
     * Note: This method doesn't actually remove the food from the game
     * but rather makes it unavailable for consumption until regenerated.
     */
    public void consume() {
        // Reset position to default (invalid) position
        this.position = new java.awt.Point(DEFAULT_POSITION);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}