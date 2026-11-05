/**
 * Food represents the food item in the Snake game.
 * It handles generation of food at random positions on the map
 * and provides access to the food's current position.
 */
public class Food {
    private int[] position;
    
    /**
     * Constructs a new Food with initial position at (0, 0).
     */
    public Food() {
        this.position = new int[]{0, 0};
    }
    
    /**
     * Generates a new food position on the map.
     * The position is randomly selected within the map boundaries.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate random x and y coordinates within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the food doesn't appear at the same position as the snake
        // For simplicity in this basic implementation, we'll just set a random position
        position[0] = (int) (Math.random() * maxX);
        position[1] = (int) (Math.random() * maxY);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food's position
     */
    public int[] getPosition() {
        return position;
    }
}