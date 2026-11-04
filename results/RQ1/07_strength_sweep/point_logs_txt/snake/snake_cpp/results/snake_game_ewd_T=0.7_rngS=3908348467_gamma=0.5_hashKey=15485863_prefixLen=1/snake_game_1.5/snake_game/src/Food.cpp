#include "Food.h"
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position.
 */
Food::Food() : consumed_(false) {
    // Initialize with a default position that will be overridden by Generate()
    position_ = {0, 0};
}

/**
 * @brief Generates food at a random position within the given bounds.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
void Food::Generate(int width, int height) {
    if (width <= 0 || height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
    
    // Generate random position within map bounds
    std::uniform_int_distribution<int> x_dist(0, width - 1);
    std::uniform_int_distribution<int> y_dist(0, height - 1);
    
    position_ = {x_dist(rng_), y_dist(rng_)};
    consumed_ = false;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
    return consumed_;
}

/**
 * @brief Marks the food as consumed.
 * 
 * This method should be called when the snake consumes the food.
 */
void Food::Consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The position of the food as a pair of integers.
 */
std::pair<int, int> Food::GetPosition() const {
    return position_;
}