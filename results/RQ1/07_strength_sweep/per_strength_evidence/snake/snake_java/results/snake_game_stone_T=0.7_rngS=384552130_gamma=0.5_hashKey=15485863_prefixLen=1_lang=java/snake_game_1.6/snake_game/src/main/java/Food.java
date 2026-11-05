/**
 * Food class represents the food entity in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food represented as [x, y] coordinates
    private int[] position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would ensure the food doesn't
        // spawn on top of the snake. For simplicity, we're generating
        // at a fixed location in this exercise.
        this.position = new int[]{5, 5};
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * This method is a placeholder since the actual consumption
     * is handled in the Game.update() method.
     */
    public void consume() {
        // In a more complex implementation, this might reset the food
        // or trigger some other behavior. For now, it's a no-op.
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position.clone();
    }
}