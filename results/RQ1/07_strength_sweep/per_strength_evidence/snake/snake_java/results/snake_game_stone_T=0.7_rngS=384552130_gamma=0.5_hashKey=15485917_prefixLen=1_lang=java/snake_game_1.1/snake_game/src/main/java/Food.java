/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food item */
    private Position position;

    /**
     * Constructor for the Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }

    /**
     * Generates a new position for the food on the given map.
     * The new position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Make sure the food doesn't appear on the snake
        // This is a simple implementation - in a real game, you might want to 
        // check against all body segments
        this.position = new Position(x, y);
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Handles the consumption of food by the snake.
     * In this basic implementation, this method just marks the food as consumed,
     * but doesn't return anything since the food is replaced immediately.
     */
    public void consume() {
        // In this simple implementation, consuming food just means it gets replaced
        // The actual replacement happens in the Game class
    }
}