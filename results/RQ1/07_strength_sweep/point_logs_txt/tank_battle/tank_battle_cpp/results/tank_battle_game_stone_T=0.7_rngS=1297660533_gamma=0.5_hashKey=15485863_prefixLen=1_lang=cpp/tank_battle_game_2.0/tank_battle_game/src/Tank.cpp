#include "Tank.h"

/**
 * @brief Constructs a new Tank object at the origin (0, 0).
 */
Tank::Tank() : position_{0, 0} {}

/**
 * @brief Destroys the Tank object.
 */
Tank::~Tank() = default;

/**
 * @brief Moves the tank to a new position.
 * 
 * @param x The x-coordinate of the new position.
 * @param y The y-coordinate of the new position.
 */
void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Fires a projectile from the tank's current position.
 * 
 * @return A pointer to the newly created projectile.
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    return new Projectile(position_.x, position_.y);
}

/**
 * @brief Gets the current position of the tank.
 * 
 * @return A struct containing the x and y coordinates of the tank's position.
 */
Tank::Position Tank::get_position() const {
    return position_;
}