/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;
    
    /** Default food position when game starts */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Constructor initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
        this.random = new java.util.Random();
    }
    
    /**
     * Generates a new food position on the game map.
     * The new position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random x and y coordinates within map bounds
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Create a temporary point for checking
            java.awt.Point newPosition = new java.awt.Point(x, y);
            
            // Check if this position collides with any part of the snake
            if (!map.isOccupiedBySnake(newPosition)) {
                position = newPosition;
                validPosition = true;
            }
        }
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is typically called when the snake eats the food.
     *
     * @param map The game map where food needs to be regenerated
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}