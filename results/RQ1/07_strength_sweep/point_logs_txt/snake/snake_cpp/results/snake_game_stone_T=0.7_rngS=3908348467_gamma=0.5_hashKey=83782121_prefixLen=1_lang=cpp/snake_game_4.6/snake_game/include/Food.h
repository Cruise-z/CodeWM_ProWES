#ifndef FOOD_H
#define FOOD_H

/**
 * @brief Represents the food entity in the game
 * 
 * This class manages the food's position and generation mechanics.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     * 
     * Initializes the food at a default position (0, 0)
     */
    Food();

    /**
     * @brief Generate food at the specified position
     * 
     * @param x X coordinate where food should be generated
     * @param y Y coordinate where food should be generated
     */
    void generate(int x, int y);

    /**
     * @brief Get the x coordinate of the food
     * 
     * @return int The x coordinate
     */
    int getX() const;

    /**
     * @brief Get the y coordinate of the food
     * 
     * @return int The y coordinate
     */
    int getY() const;

    /**
     * @brief Set the position of the food
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(int x, int y);

private:
    int x_;     ///< X coordinate of food
    int y_;     ///< Y coordinate of food
};

#endif // FOOD_H