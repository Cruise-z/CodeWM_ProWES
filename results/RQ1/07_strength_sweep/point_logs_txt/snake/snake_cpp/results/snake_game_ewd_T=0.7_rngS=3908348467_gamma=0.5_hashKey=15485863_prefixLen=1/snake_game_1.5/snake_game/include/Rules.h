#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Defines the game rules and state transition logic.
 * 
 * The Rules class encapsulates all the game logic related to
 * collision detection, food consumption, and game state management.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries or itself.
     * 
     * @param snake The snake entity to check for collisions.
     * @param map The game map to check against.
     * @return true if a collision occurred, false otherwise.
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake entity.
     * @param food The food entity.
     * @return true if the snake has consumed the food, false otherwise.
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method orchestrates the application of game rules,
     * including collision checks and food consumption handling.
     * 
     * @param snake The snake entity.
     * @param food The food entity.
     * @param map The game map.
     */
    void UpdateGameState(Snake& snake, Food& food, const Map& map);

private:
    // No private members required for this implementation
};

#endif // RULES_H