/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** The random number generator for food placement */
    private java.util.Random random;
    
    /**
     * Default constructor initializes the food with a random position.
     */
    public Food() {
        this.random = new java.util.Random();
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new food position on the map.
     * The new position is guaranteed to not collide with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake or walls
        boolean validPosition = false;
        while (!validPosition) {
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            Position newPosition = new Position(x, y);
            
            // Check if the new position is valid (not on snake body and not on walls)
            if (map.isValidPosition(newPosition)) {
                validPosition = true;
                this.position = newPosition;
            }
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }
}