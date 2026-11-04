#ifndef FOOD_H
#define FOOD_H

#include <vector>

/**
 * @brief Represents the food entity in the game.
 * Food appears randomly on the map and can be consumed by the snake.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     */
    Food();

    /**
     * @brief Generates food at a random position within the given map dimensions.
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    void Generate(int width, int height);

    /**
     * @brief Consumes the food, typically called when the snake eats it.
     */
    void Consume();

    /**
     * @brief Gets the current position of the food.
     * @return The position as a vector of integers [x, y].
     */
    std::vector<int> GetPosition() const;

    /**
     * @brief Checks if the food is currently active (not consumed).
     * @return True if the food is active, false otherwise.
     */
    bool IsConsumed() const;

private:
    std::vector<int> position_;  ///< Current position of the food
    bool consumed_;  ///< Flag indicating whether the food has been consumed
};

#endif // FOOD_H