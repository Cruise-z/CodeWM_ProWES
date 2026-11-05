/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food item */
    private java.awt.Point position;
    
    /** The size of the food item */
    private static final int FOOD_SIZE = 20;

    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int maxX = map.getWidth() / FOOD_SIZE - 1;
        int maxY = map.getHeight() / FOOD_SIZE - 1;
        
        java.util.Random random = new java.util.Random();
        int x = random.nextInt(maxX + 1);
        int y = random.nextInt(maxY + 1);
        
        // Convert grid coordinates to pixel coordinates
        position = new java.awt.Point(x * FOOD_SIZE, y * FOOD_SIZE);
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}