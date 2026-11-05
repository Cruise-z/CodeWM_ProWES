#include "Tank.h"

/**
 * @brief Construct a new Tank object at origin.
 */
Tank::Tank() : position_({0, 0}) {}

/**
 * @brief Destroy the Tank object.
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position.
 * 
 * @param x The x-coordinate of the new position.
 * @param y The y-coordinate of the new position.
 */
void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Get the current position of the tank.
 * 
 * @return A struct containing the x and y coordinates.
 */
Tank::Position Tank::get_position() const {
    return position_;
}