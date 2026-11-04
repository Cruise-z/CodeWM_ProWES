#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state updates.
 * It acts as the rule engine that governs how the game behaves.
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
     * @brief Checks if the snake has collided with boundaries or itself.
     * 
     * @param snake The snake entity to check for collisions.
     * @param map The game map to check against.
     * @return True if collision detected, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake entity to check.
     * @param food The food entity to check.
     * @return True if food is consumed, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles state transitions such as:
     * - Snake growth after food consumption
     * - Game over conditions
     * - Score updates (if applicable)
     * 
     * @param snake The snake entity to update.
     * @param food The food entity to update.
     * @param map The game map to check.
     * @return True if game should continue, false if game over.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    static constexpr int default_score_increment_ = 10;  ///< Default points awarded per food consumption
    int score_;                                         ///< Current game score
};

#endif // RULES_H