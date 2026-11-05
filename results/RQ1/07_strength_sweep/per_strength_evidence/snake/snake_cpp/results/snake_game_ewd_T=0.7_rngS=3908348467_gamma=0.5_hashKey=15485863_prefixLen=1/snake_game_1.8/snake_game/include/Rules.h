#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <cstdint>

/**
 * Implements the game rules and state transitions for the Snake game.
 * Handles collision detection, food consumption, and game state updates.
 */
class Rules {
public:
    /**
     * Constructs a new Rules instance.
     * Initializes the game rules with default settings.
     */
    Rules();

    /**
     * Checks if the snake has collided with the boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return True if a collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * Checks if the snake has consumed the food.
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return True if the snake has consumed the food, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * Updates the game state based on current conditions.
     * Handles snake movement, food consumption, and collision checks.
     * 
     * @param snake The snake in the game
     * @param food The food in the game
     * @param map The game map
     */
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /**
     * Checks if the snake's head has collided with its own body.
     * 
     * @param snake The snake to check
     * @return True if self-collision occurred, false otherwise
     */
    bool checkSelfCollision(const Snake& snake) const;

    /**
     * Checks if the snake's head is outside the map boundaries.
     * 
     * @param snake The snake to check
     * @param map The game map to check against
     * @return True if boundary collision occurred, false otherwise
     */
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
};

#endif // RULES_H