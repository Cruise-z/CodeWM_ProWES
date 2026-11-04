#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

/**
 * @brief Represents the food item in the game.
 * 
 * Food is generated at random positions on the map and can be consumed by the snake.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     */
    Food();

    /**
     * @brief Generates food at the specified position.
     * @param position Position where food should be generated
     */
    void Generate(Position position);

    /**
     * @brief Consumes the food, making it disappear.
     */
    void Consume();

    /**
     * @brief Gets the current position of the food.
     * @return Position of the food
     */
    Position GetPosition() const;

    /**
     * @brief Checks if food is currently present on the map.
     * @return True if food exists, false otherwise
     */
    bool IsPresent() const;

private:
    Position position_;  ///< Current position of the food
    bool is_present_;    ///< Flag indicating whether food is currently on the map
};

#endif // FOOD_H