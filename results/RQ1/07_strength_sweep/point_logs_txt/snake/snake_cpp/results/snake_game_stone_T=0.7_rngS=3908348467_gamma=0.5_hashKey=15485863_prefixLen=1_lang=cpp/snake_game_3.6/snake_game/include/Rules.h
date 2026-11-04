#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * Manages the game rules and state transitions.
 * Handles collision detection, food consumption logic, and game state updates.
 */
class Rules {
public:
    /**
     * Constructs a new Rules instance.
     * Initializes the rules with default settings.
     */
    Rules();

    /**
     * Checks if the snake has collided with the map boundaries or itself.
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return true if a collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * Checks if the snake has consumed the food.
     * @param snake The snake that might have consumed the food
     * @param food The food that might have been consumed
     * @return true if the snake consumed the food, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * Updates the game state based on the current conditions.
     * This method orchestrates the necessary state changes such as snake growth
     * when food is consumed.
     * @param snake The snake whose state may change
     * @param food The food whose state may change
     * @param map The game map (used for boundary checking)
     */
    void updateGameState(Snake& snake, Food& food, const Map& map) const;

private:
    /**
     * Checks if the snake's head is colliding with any part of its body.
     * @param snake The snake to check for self-collision
     * @return true if a self-collision occurred, false otherwise
     */
    bool checkSelfCollision(const Snake& snake) const;
};

#endif // RULES_H