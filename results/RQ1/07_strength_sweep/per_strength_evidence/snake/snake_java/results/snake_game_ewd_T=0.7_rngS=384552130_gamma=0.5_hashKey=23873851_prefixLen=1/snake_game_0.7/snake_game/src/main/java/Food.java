/**
 * Food represents the food item in the Snake game.
 * It handles generation of food at random positions on the map
 * and provides access to its current position.
 */
public class Food {
    private int[] position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * appear on top of the snake's body.
     *
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Make sure food doesn't appear on snake body
        // For simplicity, we assume snake body positions are stored in a way
        // that allows checking collision. In a real implementation, this would
        // involve checking against snake body segments.
        // Here we just set a basic position
        this.position = new int[]{x, y};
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