#ifndef RULES_H
#define RULES_H

class Snake;
class Map;

/**
 * @brief Represents the game rules and state transitions.
 * 
 * This class encapsulates all the business logic for determining game states,
 * collision detection, and food consumption.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the boundaries or itself.
     * @param snake Reference to the snake object
     * @param map Reference to the game map
     * @return True if collision occurred, false otherwise
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return True if food was consumed, false otherwise
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @param map Reference to the game map
     * @return True if game should continue, false if game over
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map);

private:
    static const int INITIAL_SNAKE_LENGTH_ = 3;  ///< Initial length of the snake
};

#endif // RULES_H