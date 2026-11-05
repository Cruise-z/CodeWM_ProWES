#include "Tank.h"

/**
 * @brief Construct a new Tank object
 * 
 * Initializes the tank at position 0.
 */
Tank::Tank() : position_(0) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank by a given distance
 * 
 * @param distance The distance to move the tank (can be positive or negative)
 */
void Tank::move(int distance) {
    position_ += distance;
}

/**
 * @brief Get the current position of the tank
 * 
 * @return int The x-coordinate position of the tank
 */
int Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method would typically create a new projectile at the tank's position
 * and set its initial direction/movement.
 */
void Tank::fire() {
    // Implementation would create a projectile at the tank's position
    // For now, this is a placeholder as projectile creation is handled by GameEngine
}