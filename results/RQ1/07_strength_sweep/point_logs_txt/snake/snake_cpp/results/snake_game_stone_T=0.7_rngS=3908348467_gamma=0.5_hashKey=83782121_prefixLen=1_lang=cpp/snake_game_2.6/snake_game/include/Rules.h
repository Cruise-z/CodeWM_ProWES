#ifndef RULES_H
#define RULES_H

class Snake;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checking, and game state
 * updates. It acts as the decision maker for the game's flow.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with boundaries or itself.
     * 
     * @param snake The snake entity to check for collision.
     * @param map The game map to check boundaries against.
     * @return true if a collision occurred, false otherwise.
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake The snake entity to check.
     * @param food The food entity to check against.
     * @return true if the snake's head is at the same position as the food, false otherwise.
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method handles state transitions such as growing the snake
     * when food is consumed or ending the game when a collision occurs.
     * 
     * @param snake Reference to the snake entity to update.
     * @param food Reference to the food entity to update.
     * @param map Reference to the map entity for boundary checks.
     * @return true if the game should continue, false if the game is over.
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map) const;

private:
    // No private members needed for this implementation
};

#endif // RULES_H