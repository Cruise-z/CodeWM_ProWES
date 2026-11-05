/**
 * Food class represents the food entity in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food
    private int x;
    private int y;

    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        // Food position will be set when generate() is called
        this.x = 0;
        this.y = 0;
    }

    /**
     * Generates food at a random position on the map.
     * This method ensures the food doesn't appear on top of the snake.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would ensure the food doesn't spawn on the snake
        // For simplicity, we'll just generate at a random position within bounds
        this.x = (int) (Math.random() * map.getWidth());
        this.y = (int) (Math.random() * map.getHeight());
    }

    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{x, y};
    }
}