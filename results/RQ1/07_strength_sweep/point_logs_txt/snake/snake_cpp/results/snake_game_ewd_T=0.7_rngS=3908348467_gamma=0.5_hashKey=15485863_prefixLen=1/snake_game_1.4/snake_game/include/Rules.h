#ifndef RULES_H
#define RULES_H

#include <vector>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * This class handles collision detection, food consumption logic,
 * and overall game state management.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * @param snake The snake entity to check for collisions.
     * @param map The game map to check against.
     * @return True if a collision occurred, false otherwise.
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * @param snake The snake entity.
     * @param food The food entity.
     * @return True if the snake has consumed the food, false otherwise.
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * @param snake The snake entity to potentially update.
     * @param food The food entity to potentially update.
     * @param map The game map.
     */
    void UpdateGameState(Snake& snake, Food& food, const Map& map);

private:
    // No private members required for this implementation
};

#endif // RULES_H