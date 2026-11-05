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
 * @return Position as a struct with x and y coordinates
 */
Tank::Position Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @return Pointer to the newly created projectile
 */
class Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    // with a fixed velocity (1.0f, 1.0f) for simplicity
    return new Projectile(position_.x, position_.y, 1.0f, 1.0f);
}