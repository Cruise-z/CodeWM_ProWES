#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <utility>

/**
 * @brief Food entity class
 * 
 * Manages the food's position and generation mechanics in the game.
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
     * @brief Generate food at a specified position
     * 
     * Places the food at the given position on the game map.
     * 
     * @param position Position where food should be generated
     */
    void Generate(const Point& position);

    /**
     * @brief Get the current position of the food
     * 
     * @return Point representing the food position
     */
    Point GetPosition() const;

    /**
     * @brief Check if food has been consumed
     * 
     * @return true if food has been consumed (position is invalid)
     * @return false otherwise
     */
    bool IsConsumed() const;

    /**
     * @brief Consume the food
     * 
     * Marks the food as consumed by setting its position to an invalid state.
     */
    void Consume();

private:
    Point position_;  ///< Current position of the food
    bool consumed_;   ///< Flag indicating if food has been consumed
};

#endif // FOOD_H