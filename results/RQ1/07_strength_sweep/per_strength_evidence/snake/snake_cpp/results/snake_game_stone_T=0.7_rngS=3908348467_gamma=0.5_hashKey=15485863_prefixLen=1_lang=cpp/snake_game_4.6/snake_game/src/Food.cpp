#include "Food.h"
#include <random>

/**
 * @brief Constructs a new Food object with default position.
 */
Food::Food()
    : position_({0, 0}), consumed_(true) {}  // Start as consumed to force generation on first use

/**
 * @brief Gets the current position of the food.
 * @return Position as a pair of integers (x, y).
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}

/**
 * @brief Sets the position of the food.
 * @param position New position as a pair of integers (x, y).
 */
void Food::setPosition(const std::pair<int, int>& position) {
    position_ = position;
}

/**
 * @brief Generates new food at a random position.
 * @param max_x Maximum x coordinate for generation.
 * @param max_y Maximum y coordinate for generation.
 */
void Food::generate(int max_x, int max_y) {
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, max_x - 1);
    std::uniform_int_distribution<> dis_y(0, max_y - 1);
    
    // Generate random position
    position_ = {dis_x(gen), dis_y(gen)};
    consumed_ = false;
}

/**
 * @brief Consumes the food, typically called when snake eats it.
 */
void Food::consume() {
    consumed_ = true;
}