#include "Food.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Food object
 * 
 * Initializes the food at a default position.
 */
Food::Food()
    : position_({0, 0}),
      consumed_(true) {  // Start as consumed to force generation on first use
}

/**
 * @brief Get the current position of the food
 * 
 * @return std::pair<int, int> Position of the food
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}

/**
 * @brief Set the position of the food
 * 
 * @param position New position for the food
 */
void Food::setPosition(const std::pair<int, int>& position) {
    position_ = position;
}

/**
 * @brief Generate new food at a random position
 * 
 * This method places the food at a random location on the game map.
 * The specific implementation of randomness is left to the caller.
 */
void Food::generate() {
    // Seed the random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    
    // Generate random position (example: 0-9 for both x and y)
    // In a real implementation, this would use map dimensions
    position_ = {std::rand() % 10, std::rand() % 10};
    consumed_ = false;
}

/**
 * @brief Consume the food
 * 
 * This method marks the food as consumed, typically called when
 * the snake moves to the food's position.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Check if the food is currently consumed
 * 
 * @return true if the food has been consumed
 * @return false if the food is still available
 */
bool Food::isConsumed() const {
    return consumed_;
}