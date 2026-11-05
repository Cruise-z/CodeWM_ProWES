#include "Tank.h"

/**
 * @brief Construct a new Tank object at the origin (0, 0).
 */
Tank::Tank() : position_{0, 0} {}

/**
 * @brief Destroy the Tank object.
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position.
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Get the current position of the tank.
 * 
 * @return A struct containing the x and y coordinates
 */
Tank::Position Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank's current position.
 * 
 * @return A pointer to the newly created projectile
 */
class Projectile* Tank::fire() {
    return new Projectile(position_.x, position_.y);
}