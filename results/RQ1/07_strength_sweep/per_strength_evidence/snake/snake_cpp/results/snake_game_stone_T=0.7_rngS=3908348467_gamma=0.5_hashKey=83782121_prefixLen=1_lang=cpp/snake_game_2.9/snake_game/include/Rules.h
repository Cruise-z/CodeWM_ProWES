#ifndef RULES_H
#define RULES_H

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining
 * game state changes, such as collision detection and food consumption.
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
     * @brief Checks if the snake has collided with the map boundaries or itself.
     * 
     * @param snake The snake entity to check.
     * @param map The game map to check against.
     * @return True if a collision occurred, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake The snake entity to check.
     * @param food The food entity to check against.
     * @return True if the snake's head is at the same position as the food, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles state transitions such as growing the snake
     * when food is consumed and ending the game when collisions occur.
     * 
     * @param snake The snake entity to update.
     * @param food The food entity to update.
     * @param map The game map to check against.
     * @return True if the game should continue, false if the game is over.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map) const;

private:
    // No private members required for this implementation
};

#endif // RULES_H