/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** Default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new position for the food on the map.
     * The new position is guaranteed to not overlap with the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if position is valid (not colliding with snake)
            validPosition = !map.isOccupied(newPosition);
        } while (!validPosition);
        
        // Set the new position
        this.position = newPosition;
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