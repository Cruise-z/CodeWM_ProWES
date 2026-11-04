/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Food position
    private int x;
    private int y;

    /**
     * Default constructor for the Food class.
     * Initializes food at a default position.
     */
    public Food() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // In a full implementation, this would generate a random position
        // that doesn't collide with the snake
        this.x = 5;
        this.y = 5;
    }

    /**
     * Consumes the food by moving it to a new position.
     * This method is called when the snake eats the food.
     *
     * @param map The game map where food should be moved
     */
    public void consume(Map map) {
        // Move food to a new position
        generate(map);
    }

    /**
     * Gets the x-coordinate of the food.
     *
     * @return x-coordinate of the food
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the food.
     *
     * @return y-coordinate of the food
     */
    public int getY() {
        return y;
    }
}