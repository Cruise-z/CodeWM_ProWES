#ifndef RULES_H
#define RULES_H

#include <vector>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining game state,
 * collision detection, and food consumption events. It acts as the decision maker
 * for the game's progression and determines when the game should end.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings for game logic.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries.
     * 
     * @param snake Reference to the snake entity to check.
     * @param map Reference to the game map to check against.
     * @return True if the snake's head has hit a boundary, false otherwise.
     */
    bool check_boundary_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @param snake Reference to the snake entity to check.
     * @return True if the snake's head has intersected with any of its body segments, false otherwise.
     */
    bool check_self_collision(const Snake& snake) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake Reference to the snake entity to check.
     * @param food Reference to the food entity to check.
     * @return True if the snake's head is at the same position as the food, false otherwise.
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method evaluates whether the game should continue or end based on
     * collision checks and other game conditions.
     * 
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @param map Reference to the game map.
     * @param game_over Reference to a boolean flag that indicates if the game has ended.
     * @return True if the game state was updated, false otherwise.
     */
    bool update_game_state(const Snake& snake, const Food& food, const Map& map, bool& game_over) const;

    /**
     * @brief Determines if the game is over.
     * 
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @param map Reference to the game map.
     * @param game_over Reference to a boolean flag that indicates if the game has ended.
     * @return True if the game is over (either due to collision or other conditions), false otherwise.
     */
    bool is_game_over(const Snake& snake, const Food& food, const Map& map, const bool& game_over) const;

private:
    // No private members required for this implementation
};

#endif // RULES_H