/**
 * Food class represents the food entity in the game.
 * It handles food generation at random positions and provides access to its position.
 */
public class Food {
    // Position of the food
    private int x;
    private int y;
    
    /**
     * Constructor initializes the food at a default position.
     */
    public Food() {
        // Initialize at a default position
        this.x = 0;
        this.y = 0;
    }
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate random coordinates within map boundaries
        // Assuming map has methods getWidth() and getHeight()
        this.x = (int) (Math.random() * map.getWidth());
        this.y = (int) (Math.random() * map.getHeight());
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return An array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{x, y};
    }
}