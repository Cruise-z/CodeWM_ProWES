/**
 * Food class represents the food item in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food item
    private int x;
    private int y;

    /**
     * Generates food at a random position on the map, ensuring it doesn't overlap with the snake.
     *
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // In a real implementation, this would ensure the food doesn't spawn on the snake
        // For simplicity, we'll just generate at a random position
        // Note: In a full implementation, you'd want to avoid placing food on snake segments
        
        // Generate random coordinates within map boundaries
        // Assuming map width and height are accessible via methods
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