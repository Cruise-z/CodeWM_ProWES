#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions
 * 
 * This class contains all the business logic for the snake game,
 * including collision detection, food consumption checking, and
 * game state management.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Destroy the Rules object
     */
    ~Rules();

    /**
     * @brief Check if the snake has collided with boundaries or itself
     * 
     * @param snake Reference to the snake object
     * @param map Reference to the game map
     * @return true if collision occurred
     * @return false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return true if food was consumed
     * @return false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @param map Reference to the game map
     * @return true if game should continue
     * @return false if game should end
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Additional rule parameters can be added here if needed
    // For example: score tracking, speed adjustments, etc.
};

#endif // RULES_H