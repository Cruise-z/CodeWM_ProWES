#include "Food.h"
#include <random>

/**
 * @brief Construct a new Food object
 */
Food::Food() : position_(0, 0) {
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
    static std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
    static std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
    
    // Generate random position
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
}