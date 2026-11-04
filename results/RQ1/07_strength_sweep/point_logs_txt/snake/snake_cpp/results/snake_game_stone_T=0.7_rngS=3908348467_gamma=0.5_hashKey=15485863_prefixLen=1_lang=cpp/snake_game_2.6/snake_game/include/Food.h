#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * Food appears on the game map and can be consumed by the snake.
 * When consumed, it triggers the snake to grow.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance with default properties.
     * 
     * Initializes the food at a default position.
     */
    Food();

    /**
     * @brief Generates new food at a random position on the map.
     * 
     * @param max_x The maximum x-coordinate for food placement.
     * @param max_y The maximum y-coordinate for food placement.
     */
    void generate(int max_x, int max_y);

    /**
     * @brief Consumes the food, removing it from the game.
     * 
     * This method is called when the snake collides with the food.
     */
    void consume();

    /**
     * @brief Checks if the food is currently active (not consumed).
     * 
     * @return true if the food is active, false otherwise.
     */
    bool isActive() const;

    /**
     * @brief Gets the position of the food.
     * 
     * @return The coordinates of the food as a pair of integers.
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Sets the position of the food.
     * 
     * @param position The new position for the food.
     */
    void setPosition(const std::pair<int, int>& position);

private:
    /// The position of the food on the game map
    std::pair<int, int> position_;

    /// Flag indicating whether the food is currently active
    bool active_;
};

#endif // FOOD_H