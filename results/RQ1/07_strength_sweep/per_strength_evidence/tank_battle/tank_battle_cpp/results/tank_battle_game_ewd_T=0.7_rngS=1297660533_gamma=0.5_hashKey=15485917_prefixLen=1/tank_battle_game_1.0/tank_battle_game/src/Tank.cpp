#include "Tank.h"

/**
 * @brief Construct a new Tank object at origin (0, 0)
 */
Tank::Tank() : position_{0.0f, 0.0f} {}

/**
 * @brief Move the tank to a new position
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Tank::move(float x, float y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Get the current position of the tank
 * 
 * @return Position Current position of the tank
 */
Position Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @return Position Position where the projectile was fired from
 */
Position Tank::fire() const {
    return position_;
}