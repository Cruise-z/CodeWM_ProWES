#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the logic for checking game conditions
 * such as collisions and food consumption, and updating the game state
 * accordingly.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rule engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the boundaries or itself.
     * 
     * @param snake The snake entity to check for collisions
     * @param map The game map to check boundary collisions against
     * @return true if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake entity
     * @param food The food entity
     * @return true if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * @param snake The snake entity
     * @param food The food entity
     * @param map The game map
     * @return true if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map) const;

private:
    static constexpr int DEFAULT_SCORE_INCREMENT = 10;  ///< Default points awarded for food consumption
};

#endif // RULES_H