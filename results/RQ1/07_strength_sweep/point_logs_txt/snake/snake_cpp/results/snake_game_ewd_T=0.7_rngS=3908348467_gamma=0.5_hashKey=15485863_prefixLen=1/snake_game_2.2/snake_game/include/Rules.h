#ifndef RULES_H
#define RULES_H

#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Game rules and state transition manager
 * 
 * This class encapsulates all the game rules including collision detection,
 * food consumption logic, and game state updates. It provides methods to
 * evaluate game conditions and manage state transitions.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check for collisions between snake and game boundaries/map
     * 
     * Evaluates whether the snake's head position is outside the valid
     * game map boundaries or collides with its own body segments.
     * 
     * @param snake The snake object to check for collisions
     * @param map The game map to check against
     * @return true if collision detected, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if snake has consumed food
     * 
     * Determines whether the snake's head is currently positioned at
     * the same location as the food item.
     * 
     * @param snake The snake object to check
     * @param food The food object to check against
     * @return true if food is consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * This method orchestrates the necessary state updates including:
     * - Checking for collisions
     * - Checking for food consumption
     * - Updating snake position and growth
     * - Regenerating food when consumed
     * 
     * @param snake The snake object to update
     * @param food The food object to update
     * @param map The game map to use for boundary checking
     */
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /// Flag to track if game is currently running (used for collision checks)
    bool is_running_;
};

#endif // RULES_H