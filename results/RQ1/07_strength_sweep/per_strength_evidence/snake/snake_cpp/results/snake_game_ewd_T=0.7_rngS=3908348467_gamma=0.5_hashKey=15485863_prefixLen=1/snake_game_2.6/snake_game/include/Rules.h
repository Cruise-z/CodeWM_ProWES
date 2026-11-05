#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions for the Snake game.
 * 
 * The Rules class handles all game logic related to collision detection,
 * food consumption, and game state updates. It acts as the decision maker
 * for the game's flow and determines when the game should end.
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
     * @brief Checks if the snake collides with map boundaries or itself.
     * 
     * Determines whether the snake's head position is outside the map
     * boundaries or intersects with any of its own body segments.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return True if collision occurs, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * Determines whether the snake's head is at the same position as the food.
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return True if food is consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method orchestrates the necessary state changes such as
     * growing the snake when food is consumed and updating game over status.
     * 
     * @param snake The snake whose state may change
     * @param food The food whose state may change
     * @param map The game map (used for boundary checks)
     * @return True if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    bool game_over_; ///< Flag indicating if the game has ended
};

#endif // RULES_H