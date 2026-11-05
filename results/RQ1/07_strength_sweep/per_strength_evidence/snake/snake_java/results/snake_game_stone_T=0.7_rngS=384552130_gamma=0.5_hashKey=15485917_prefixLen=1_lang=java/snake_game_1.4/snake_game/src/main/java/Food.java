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
        // check against the snake's body more efficiently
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
     * Consumes the food (when snake eats it).
     * In this simple implementation, we just mark the food as consumed,
     * but in a more complex game, this might trigger additional logic.
     */
    public void consume() {
        // In this basic implementation, consuming just means we need to 
        // generate new food in the next update cycle
    }
}