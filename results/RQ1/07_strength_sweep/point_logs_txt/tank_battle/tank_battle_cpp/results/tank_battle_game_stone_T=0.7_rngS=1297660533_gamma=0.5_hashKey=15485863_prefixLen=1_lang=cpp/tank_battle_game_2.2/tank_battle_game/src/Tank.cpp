#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Constructs a new Tank object at origin (0, 0).
 */
Tank::Tank() : position_(0, 0) {}

/**
 * @brief Moves the tank to a new position.
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Fires a projectile from the tank's current position.
 * 
 * @return Pointer to the newly created Projectile object
 */
Projectile* Tank::fire() {
    return new Projectile(position_.x, position_.y);
}

/**
 * @brief Gets the current position of the tank.
 * 
 * @return Current position as a Point structure
 */
Point Tank::get_position() const {
    return position_;
}