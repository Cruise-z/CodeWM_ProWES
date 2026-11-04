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
 * @param x X coordinate of the new position
 * @param y Y coordinate of the new position
 */
void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Get the current position of the tank
 * 
 * @return Point Current position of the tank
 */
Point Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // For simplicity, we're returning a new Projectile instance
    // In a real implementation, this might involve more complex logic
    return new Projectile();
}