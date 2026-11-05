#include "Food.h"
#include "Map.h"
#include <algorithm>
#include <stdexcept>

/**
 * @brief Construct a new Food object
 */
Food::Food() : position_(0, 0), is_active_(false) {
    // Initialize random number generator with a seed
    rng_.seed(std::random_device{}());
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
    is_active_ = true;
}

/**
 * @brief Generate new food at a random position on the map
 * @param map Game map to generate food on
 */
void Food::generate(const Map& map) {
    if (!map.isInBounds(position_)) {
        // If current position is out of bounds, generate a new one
        std::uniform_int_distribution<int> x_dist(0, map.getWidth() - 1);
        std::uniform_int_distribution<int> y_dist(0, map.getHeight() - 1);
        
        position_.x = x_dist(rng_);
        position_.y = y_dist(rng_);
    } else {
        // If current position is valid, we just need to ensure it's active
        is_active_ = true;
    }
}

/**
 * @brief Consume the food (typically called when snake eats it)
 */
void Food::consume() {
    is_active_ = false;
}