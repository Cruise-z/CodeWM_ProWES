#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements game rules and state transitions for the snake game.
 * 
 * The Rules class manages all game logic including collision detection,
 * food consumption checks, and game state updates. It serves as the
 * decision-making layer that determines what happens in response to
 * snake movements and events.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance with default settings.
     * 
     * Initializes the rules engine with default parameters for game logic.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with walls or itself.
     * 
     * Evaluates whether the snake's current head position violates
     * game boundaries or results in self-collision.
     * 
     * @param snake The snake entity to check for collisions
     * @param map The game map defining boundaries
     * @return true if a collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines whether the snake's head position matches the food position.
     * 
     * @param snake The snake entity to check for food consumption
     * @param food The food item to check against
     * @return true if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies game logic such as growing the snake when food is consumed
     * and generating new food when needed.
     * 
     * @param snake The snake entity whose state may change
     * @param food The food item whose state may change
     * @param map The game map (used for food generation)
     */
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /** @brief Flag indicating if the game is currently running */
    bool is_running_;
};

#endif // RULES_H