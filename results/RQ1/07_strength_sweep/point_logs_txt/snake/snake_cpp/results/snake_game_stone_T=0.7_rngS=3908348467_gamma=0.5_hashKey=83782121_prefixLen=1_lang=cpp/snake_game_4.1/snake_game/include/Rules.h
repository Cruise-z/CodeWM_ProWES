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
     * @brief Check if snake collides with boundaries or itself
     * 
     * @param snake the snake to check
     * @param map the game map
     * @return true if collision occurs
     * @return false if no collision
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if snake has consumed food
     * 
     * @param snake the snake to check
     * @param food the food to check
     * @return true if snake head is at same position as food
     * @return false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * @param snake reference to the snake object
     * @param food reference to the food object
     * @param map reference to the map object
     * @return true if game should continue
     * @return false if game should end
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Rules may have internal state if needed
    // For now, this is a pure rule implementation
};

#endif // RULES_H