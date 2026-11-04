#include "Tank.h"
#include <utility>

/**
 * @brief Construct a new Tank object at origin (0, 0).
 */
Tank::Tank() : position_(std::make_pair(0, 0)) {}

/**
 * @brief Construct a new Tank object at specified position.
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 */
Tank::Tank(int x, int y) : position_(std::make_pair(x, y)) {}

/**
 * @brief Destroy the Tank object.
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position.
 * 
 * @param x New x-coordinate
 * @param y New y-coordinate
 */
void Tank::move(int x, int y) {
    position_.first = x;
    position_.second = y;
}

/**
 * @brief Get the current position of the tank.
 * 
 * @return Position as a pair of integers (x, y)
 */
std::pair<int, int> Tank::get_position() const {
    return position_;
}