/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;

    /**
     * Generates food at a random position on the map that doesn't collide with the snake.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position
        java.util.Random random = new java.util.Random();
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Keep generating until we find a position not occupied by snake
        do {
            int x = random.nextInt(maxX + 1);
            int y = random.nextInt(maxY + 1);
            position = new java.awt.Point(x, y);
        } while (map.isOccupied(position));
    }

    /**
     * Gets the current position of the food.
     *
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return position;
    }

    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, consuming food just means
        // we need to generate new food at a different location
        // The actual generation is handled by the Game class
    }
}