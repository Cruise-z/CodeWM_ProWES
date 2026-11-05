#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object at the origin (0, 0)
 */
Tank::Tank() : position_{0, 0} {}

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(int x, int y) : position_{x, y} {}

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
 * @return Position represented as a struct with x and y coordinates
 */
Tank::Position Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @return Pointer to the newly created projectile
 */
class Projectile* Tank::fire() {
    // Create a projectile at the tank's current position
    // For simplicity, we'll shoot towards (100, 100) as a fixed target
    return new Projectile(position_.x, position_.y, 100, 100);
}