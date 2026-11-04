#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

/**
 * @brief Food entity class
 * 
 * This class represents the food in the game, handling its generation
 * and consumption mechanics.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     */
    Food();

    /**
     * @brief Get the current position of the food
     * @return Position of the food
     */
    Position getPosition() const;

    /**
     * @brief Set the position of the food
     * @param pos New position for the food
     */
    void setPosition(const Position& pos);

    /**
     * @brief Generate new food at a random position on the map
     * @param map Game map to generate food on
     */
    void generate(const Map& map);

    /**
     * @brief Consume the food (typically called when snake eats it)
     */
    void consume();

    /**
     * @brief Check if food is currently available (not consumed)
     * @return true if food exists, false otherwise
     */
    bool isAvailable() const;

private:
    Position position_;    ///< Current position of the food
    bool available_;       ///< Flag indicating if food is currently available
};

#endif // FOOD_H