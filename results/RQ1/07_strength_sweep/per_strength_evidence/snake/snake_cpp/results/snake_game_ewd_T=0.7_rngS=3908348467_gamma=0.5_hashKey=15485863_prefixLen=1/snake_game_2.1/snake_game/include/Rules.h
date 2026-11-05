#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Game rules and state transition manager
 * 
 * This class encapsulates all game logic including collision detection,
 * food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check if snake has collided with boundaries or itself
     * @param snake The snake to check
     * @param map The game map
     * @return true if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if snake has consumed food
     * @param snake The snake to check
     * @param food The food to check
     * @return true if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * @param snake The snake in the game
     * @param food The food in the game
     * @param map The game map
     */
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper method to check if snake head is at food position
    bool isSnakeAtFood(const Snake& snake, const Food& food) const;
};

#endif // RULES_H