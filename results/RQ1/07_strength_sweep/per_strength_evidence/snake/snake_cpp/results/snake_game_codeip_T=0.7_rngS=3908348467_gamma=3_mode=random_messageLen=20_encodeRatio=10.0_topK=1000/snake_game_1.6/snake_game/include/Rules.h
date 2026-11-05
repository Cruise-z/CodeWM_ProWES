#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game state changes, collision detection, and food consumption.
 * It acts as the decision maker for the game's flow.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Check if the snake has collided with boundaries or itself.
     * 
     * Determines whether the snake's current position is invalid due to
     * hitting the map boundaries or colliding with its own body.
     * 
     * @param snake Reference to the snake entity.
     * @param map Reference to the game map.
     * @return true if a collision occurred.
     * @return false if no collision occurred.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed food.
     * 
     * Determines whether the snake's head position matches the food position.
     * 
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @return true if food was consumed.
     * @return false if no food was consumed.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions.
     * 
     * Applies all necessary state transitions such as growing the snake
     * when food is consumed, or ending the game when a collision occurs.
     * 
     * @param snake Reference to the snake entity.
     * @param food Reference to the food entity.
     * @param map Reference to the game map.
     * @return true if the game should continue.
     * @return false if the game has ended.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // No private members needed for current implementation
};

#endif // RULES_H