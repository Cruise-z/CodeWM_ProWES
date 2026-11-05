#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Represents the food entity in the game.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food object.
     */
    Food();

    /**
     * @brief Generates new food at a random position on the map.
     * @param map_width Width of the game map.
     * @param map_height Height of the game map.
     * @param snake Reference to the snake to avoid placing food on it.
     */
    void generate(uint16_t map_width, uint16_t map_height, const Snake& snake);

    /**
     * @brief Consumes the food, returning true if successfully consumed.
     * @return True if food was consumed, false otherwise.
     */
    bool consume();

    /**
     * @brief Sets the position of the food.
     * @param position The new position for the food.
     */
    void setPosition(const Point& position);

    /**
     * @brief Gets the current position of the food.
     * @return The position of the food.
     */
    Point getPosition() const;

    /**
     * @brief Checks if food is currently available.
     * @return True if food exists, false otherwise.
     */
    bool isAvailable() const;

private:
    Point position_; ///< Position of the food
    bool available_; ///< Whether food is currently available
};

#endif // FOOD_H