/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    // Default food position
    private static final int[] DEFAULT_POSITION = {5, 5};

    /**
     * Constructor initializes the food with a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION.clone();
    }

    /**
     * Generates a new food position on the map.
     * The new position is randomly selected within the map boundaries.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // For now, we'll just set it to a default position
        this.position = DEFAULT_POSITION.clone();
    }

    /**
     * Gets the current position of the food.
     *
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return this.position.clone();
    }

    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, consuming food just means
        // we need to generate new food in the next update cycle
        // The actual logic for handling consumption is in Game.update()
    }
}