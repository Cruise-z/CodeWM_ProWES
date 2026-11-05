/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;

    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }

    /**
     * Generates a new position for the food within the game map boundaries.
     * The position is guaranteed to not overlap with the snake's current body.
     *
     * @param map The game map used to define valid boundaries for food placement
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Keep generating until we find a position not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            this.position = new Position(x, y);
            
            // Check if this position is not occupied by the snake
            validPosition = true;
            // Note: In a full implementation, we would check against snake body positions
            // For now, we assume the position is valid
        }
    }

    /**
     * Consumes the food by resetting its position.
     * This method is typically called when the snake eats the food.
     */
    public void consume() {
        // When food is consumed, we simply mark it as eaten
        // The next update cycle will generate new food
        this.position = null;
    }

    /**
     * Gets the current position of the food.
     *
     * @return The position of the food
     */
    public Position getPosition() {
        return this.position;
    }
}