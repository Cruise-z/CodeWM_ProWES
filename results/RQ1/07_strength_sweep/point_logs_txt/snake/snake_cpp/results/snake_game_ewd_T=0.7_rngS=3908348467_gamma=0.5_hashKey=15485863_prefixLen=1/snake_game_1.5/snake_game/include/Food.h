#ifndef FOOD_H
#define FOOD_H

#include <utility>
#include <random>

/**
 * @brief Represents a food item in the game.
 * 
 * The Food class handles the generation and consumption of food items.
 * It provides methods to generate food at random positions and to check
 * if the food has been consumed by the snake.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generates food at a random position within the given bounds.
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    void Generate(int width, int height);

    /**
     * @brief Checks if the food has been consumed.
     * 
     * @return true if the food has been consumed, false otherwise.
     */
    bool IsConsumed() const;

    /**
     * @brief Marks the food as consumed.
     * 
     * This method should be called when the snake consumes the food.
     */
    void Consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return The position of the food as a pair of integers.
     */
    std::pair<int, int> GetPosition() const;

private:
    std::pair<int, int> position_;  ///< The current position of the food
    bool consumed_;                 ///< Flag indicating if the food has been consumed
    std::mt19937 rng_;              ///< Random number generator for food placement
};

#endif // FOOD_H