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
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the boundaries or itself.
     * 
     * Determines if the snake's head position is outside the map boundaries
     * or intersects with any of its body segments.
     * 
     * @param snake Reference to the snake entity to check.
     * @param map Reference to the game map to check boundaries.
     * @return True if a collision occurred, false otherwise.
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines if the snake's head position matches the food position.
     * 
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @return True if the snake has eaten the food, false otherwise.
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies the rules to determine what happens next in the game.
     * This includes checking for collisions, food consumption, and updating
     * the score or game over status accordingly.
     * 
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @param map Reference to the game map.
     * @param game_over Reference to a boolean flag indicating if the game is over.
     * @param score Reference to an integer representing the current score.
     */
    void update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over, int& score) const;

private:
    static const int INITIAL_SCORE = 0;  ///< Default initial score value
    static const int POINTS_PER_FOOD = 10;  ///< Points awarded for each food consumed
};

#endif // RULES_H