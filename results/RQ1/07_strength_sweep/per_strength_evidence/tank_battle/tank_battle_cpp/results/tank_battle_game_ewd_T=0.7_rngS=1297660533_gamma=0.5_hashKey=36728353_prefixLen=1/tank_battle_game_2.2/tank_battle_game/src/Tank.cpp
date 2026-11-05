#include "Tank.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank() : position_(0) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() {}

/**
 * @brief Move the tank by a given distance
 * 
 * @param distance The distance to move the tank (can be positive or negative)
 */
void Tank::move(int distance) {
    position_ += distance;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @return int The position where the projectile was fired from
 */
int Tank::fire() {
    return position_;
}

/**
 * @brief Get the current position of the tank
 * 
 * @return int The x-coordinate position of the tank
 */
int Tank::get_position() const {
    return position_;
}