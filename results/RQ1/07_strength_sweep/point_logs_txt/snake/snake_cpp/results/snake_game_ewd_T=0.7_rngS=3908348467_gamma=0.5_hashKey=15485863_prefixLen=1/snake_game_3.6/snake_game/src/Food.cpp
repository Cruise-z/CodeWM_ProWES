#include "Food.h"
#include <random>

/**
 * @brief Construct a new Food object
 */
Food::Food()
    : position_(0, 0),
      available_(false) {
}

/**
 * @brief Get the current position of the food
 * @return Position of the food
 */
Position Food::getPosition() const {
    return position_;
}

/**
 * @brief Set the position of the food
 * @param pos New position for the food
 */
void Food::setPosition(const Position& pos) {
    position_ = pos;
}

/**
 * @brief Generate new food at a random position on the map
 * @param map Game map to generate food on
 */
void Food::generate(const Map& map) {
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
    
    // Generate random position
    position_.x = x_dist(gen);
    position_.y = y_dist(gen);
    
    // Mark food as available
    available_ = true;
}

/**
 * @brief Consume the food (typically called when snake eats it)
 */
void Food::consume() {
    available_ = false;
}

/**
 * @brief Check if food is currently available (not consumed)
 * @return true if food exists, false otherwise
 */
bool Food::isAvailable() const {
    return available_;
}