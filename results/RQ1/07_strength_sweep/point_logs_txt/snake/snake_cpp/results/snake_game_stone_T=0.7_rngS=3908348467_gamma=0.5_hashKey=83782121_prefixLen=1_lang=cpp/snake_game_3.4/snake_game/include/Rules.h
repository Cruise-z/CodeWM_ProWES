#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions
 * 
 * This class contains all the business logic for the game rules,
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
     * @brief Check if the snake has collided with the map boundaries
     * 
     * @param snake Reference to the snake object
     * @param map Reference to the map object
     * @return true if collision with boundaries occurred
     * @return false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return true if snake head is at the same position as food
     * @return false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @param map Reference to the map object
     * @return true if game should continue
     * @return false if game should end
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Game rules parameters
    static constexpr int DEFAULT_GAME_SPEED = 100; // milliseconds
};

#endif // RULES_H