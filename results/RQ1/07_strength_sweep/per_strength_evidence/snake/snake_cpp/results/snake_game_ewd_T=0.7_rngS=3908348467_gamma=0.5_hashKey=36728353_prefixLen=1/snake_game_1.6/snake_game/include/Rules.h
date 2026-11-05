#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining game state
 * transitions, including collision detection, food consumption handling,
 * and overall game rule enforcement.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object.
     * 
     * Initializes the rule engine with default settings.
     */
    Rules();

    /**
     * @brief Check if the snake has collided with itself or the map boundaries.
     * 
     * @param snake The snake entity to check for collisions.
     * @param map The game map to check against.
     * @return true if a collision occurred.
     * @return false if no collision occurred.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food.
     * 
     * @param snake The snake entity to check.
     * @param food The food entity to check against.
     * @return true if the snake's head position matches the food position.
     * @return false if the snake's head position does not match the food position.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update the game state based on current conditions.
     * 
     * Processes collisions, food consumption, and other game state changes.
     * 
     * @param snake The snake entity to update.
     * @param food The food entity to update.
     * @param map The game map to check against.
     * @return true if the game should continue.
     * @return false if the game has ended.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /**
     * @brief Check if the snake's head position is overlapping with any part of its body.
     * 
     * @param snake The snake entity to check.
     * @return true if self-collision occurred.
     * @return false if no self-collision occurred.
     */
    bool checkSelfCollision(const Snake& snake) const;
};

#endif // RULES_H