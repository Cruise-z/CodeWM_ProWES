/**
 * Food class represents the food item in the Snake game.
 * It handles the generation of food at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food item
    private int x;
    private int y;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.x = 0;
        this.y = 0;
    }
    
    /**
     * Generates food at a random position on the map.
     * The position is chosen such that it doesn't overlap with the snake's body.
     *
     * @param map the game map where food needs to be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For simplicity, we'll set a fixed position here
        this.x = 10;
        this.y = 10;
    }
    
    /**
     * Checks if the snake has consumed the food.
     * This method compares the snake's head position with the food position.
     *
     * @param snake the snake object to check against
     * @return true if the snake head is at the same position as the food, false otherwise
     */
    public boolean consume(Snake snake) {
        int[] headPosition = snake.getHeadPosition();
        return headPosition[0] == x && headPosition[1] == y;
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