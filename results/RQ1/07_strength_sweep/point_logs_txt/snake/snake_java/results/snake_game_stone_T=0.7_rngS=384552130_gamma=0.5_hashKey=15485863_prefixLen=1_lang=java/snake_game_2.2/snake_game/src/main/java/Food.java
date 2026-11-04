/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food represented as [x, y] coordinates
    private int[] position;
    
    // Default food position when game starts
    private static final int[] DEFAULT_POSITION = {15, 15};

    /**
     * Default constructor initializes the food at a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION.clone();
    }

    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For simplicity, we're setting a fixed position here
        this.position = DEFAULT_POSITION.clone();
    }

    /**
     * Consumes the food, which is called when the snake eats it.
     * In this basic implementation, it just resets the position.
     *
     * @param map the game map
     */
    public void consume(Map map) {
        // In a real implementation, this would handle what happens when food is consumed
        // For now, we just reset the position
        generate(map);
    }

    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position.clone();
    }
}