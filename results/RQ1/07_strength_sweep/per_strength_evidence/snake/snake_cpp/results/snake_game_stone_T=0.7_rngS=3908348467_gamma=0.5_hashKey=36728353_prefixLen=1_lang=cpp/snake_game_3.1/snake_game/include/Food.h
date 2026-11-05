#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the position of the food item on the game map.
 * It provides methods to generate food at random positions and retrieve
 * the current food position.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object.
     * 
     * Initializes the food with a default invalid position.
     */
    Food();

    /**
     * @brief Generate food at a random position on the map.
     * 
     * Places the food at a random position that is not occupied by the snake.
     * 
     * @param map The game map where food should be generated.
     */
    void generate(const Map& map);

    /**
     * @brief Get the current position of the food.
     * 
     * @return The position of the food as a Point.
     */
    Point getPosition() const;

    /**
     * @brief Set the position of the food.
     * 
     * @param position The new position for the food.
     */
    void setPosition(const Point& position);

private:
    Point position_;  ///< The current position of the food
};

#endif // FOOD_H