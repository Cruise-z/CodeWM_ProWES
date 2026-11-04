#ifndef RULES_H
#define RULES_H

class Snake;
class Map;

/**
 * @brief Implements game rules and state transitions
 * 
 * This class contains all the business logic for determining game state,
 * collision detection, and food consumption rules.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check if the snake collides with walls or itself
     * 
     * @param snake Reference to the snake object
     * @param map Reference to the game map
     * @param newX New x position to check
     * @param newY New y position to check
     * @return true if collision occurs
     * @return false if no collision
     */
    bool checkCollision(const Snake& snake, const Map& map, int newX, int newY) const;

    /**
     * @brief Check if snake has consumed food at current position
     * 
     * @param snake Reference to the snake object
     * @param foodX X coordinate of food
     * @param foodY Y coordinate of food
     * @return true if snake head is at food position
     * @return false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, int foodX, int foodY) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * @param snake Reference to the snake object
     * @param foodX X coordinate of food
     * @param foodY Y coordinate of food
     * @param hasEaten Reference to boolean indicating if food was eaten
     * @return true if game should continue
     * @return false if game over
     */
    bool updateGameState(Snake& snake, int foodX, int foodY, bool& hasEaten) const;

private:
    // No private members needed for current implementation
};

#endif // RULES_H