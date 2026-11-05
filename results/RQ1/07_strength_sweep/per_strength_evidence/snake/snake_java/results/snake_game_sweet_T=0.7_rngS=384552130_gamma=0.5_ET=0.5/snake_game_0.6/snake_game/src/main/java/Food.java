/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default position for food generation */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);
    
    /**
     * Default constructor for Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new java.awt.Point(DEFAULT_POSITION.x, DEFAULT_POSITION.y);
    }
    
    /**
     * Generates a new position for the food on the game map.
     * This method ensures the new position doesn't collide with the snake's body.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the new position collides with snake body
            validPosition = !map.isOccupiedBySnake(newPosition);
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * In this simple implementation, we just mark the food as consumed
     * by setting its position to a default location.
     * The actual generation happens in the generate method.
     */
    public void consume() {
        // For simplicity, we don't actually "eat" the food here
        // The food is regenerated when the snake moves into its position
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return new java.awt.Point(position.x, position.y);
    }
}