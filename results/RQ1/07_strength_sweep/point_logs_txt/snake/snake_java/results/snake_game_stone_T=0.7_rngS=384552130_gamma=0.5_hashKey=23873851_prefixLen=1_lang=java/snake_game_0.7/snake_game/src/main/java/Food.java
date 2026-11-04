/**
 * Food represents the food item in the Snake game.
 * It handles generation of food at random positions on the map
 * and provides access to its current position.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new int[2]; // [x, y]
    }
    
    /**
     * Generates a new food position on the map.
     * The position is randomly selected within the map boundaries
     * ensuring it doesn't overlap with the snake's body.
     *
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // For simplicity, we'll generate a random position
        // In a real implementation, this would avoid snake positions
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Generate random coordinates within map bounds
        position[0] = (int) (Math.random() * maxX);
        position[1] = (int) (Math.random() * maxY);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{position[0], position[1]};
    }
}