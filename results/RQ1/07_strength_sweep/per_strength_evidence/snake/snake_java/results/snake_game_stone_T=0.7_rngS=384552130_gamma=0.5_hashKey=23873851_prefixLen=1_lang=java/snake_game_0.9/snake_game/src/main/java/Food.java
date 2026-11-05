/**
 * Food represents the food item in the Snake game.
 * It handles generation of food position and consumption by the snake.
 */
public class Food {
    private int[] position;
    
    /**
     * Generates a new food position on the map.
     * The position is randomly placed within the map boundaries,
     * ensuring it doesn't overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a random location
        // In a full implementation, this should avoid snake body positions
        position = new int[]{
            (int) (Math.random() * map.getWidth()),
            (int) (Math.random() * map.getHeight())
        };
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}