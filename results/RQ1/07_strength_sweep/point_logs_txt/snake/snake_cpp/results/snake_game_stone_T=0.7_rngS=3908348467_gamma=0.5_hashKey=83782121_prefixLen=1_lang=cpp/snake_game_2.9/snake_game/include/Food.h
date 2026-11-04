#ifndef FOOD_H
#define FOOD_H

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and generation within the game map.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at position (0, 0).
     */
    Food();

    /**
     * @brief Generates food at a random position within the given dimensions.
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    void generate(int width, int height);

    /**
     * @brief Gets the current x position of the food.
     * 
     * @return The x coordinate of the food.
     */
    int getX() const;

    /**
     * @brief Gets the current y position of the food.
     * 
     * @return The y coordinate of the food.
     */
    int getY() const;

    /**
     * @brief Sets the position of the food.
     * 
     * @param x The new x coordinate.
     * @param y The new y coordinate.
     */
    void setPosition(int x, int y);

private:
    int x_;  ///< The x coordinate of the food
    int y_;  ///< The y coordinate of the food
};

#endif // FOOD_H