#ifndef FOOD_H
#define FOOD_H

/**
 * @brief Represents the food entity in the game
 * 
 * This class manages the food's position and generation logic.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     */
    Food();

    /**
     * @brief Generate food at a random position within the given map dimensions
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    void generate(int width, int height);

    /**
     * @brief Consume the food (currently does nothing, but can be extended)
     */
    void consume();

    /**
     * @brief Get the food's current x position
     * 
     * @return int The x coordinate of the food
     */
    int getX() const;

    /**
     * @brief Get the food's current y position
     * 
     * @return int The y coordinate of the food
     */
    int getY() const;

private:
    int x_;         ///< X coordinate of food position
    int y_;         ///< Y coordinate of food position
};

#endif // FOOD_H