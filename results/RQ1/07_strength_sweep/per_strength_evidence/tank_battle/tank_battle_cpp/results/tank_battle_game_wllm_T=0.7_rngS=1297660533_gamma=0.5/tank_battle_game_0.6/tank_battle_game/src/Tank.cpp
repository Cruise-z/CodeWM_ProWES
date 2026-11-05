#include "Tank.h"

/**
 * @brief Construct a new Tank object at origin (0, 0)
 */
Tank::Tank() : position_{0, 0} {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Tank::move(int x, int y) {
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
 * @brief Fire a projectile from the tank
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    return new Projectile(position_.x, position_.y);
}