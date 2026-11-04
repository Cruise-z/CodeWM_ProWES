#include "Tank.h"
#include "Projectile.h"
#include <utility>

/**
 * @brief Construct a new Tank object at origin (0, 0).
 */
Tank::Tank() : position_(0, 0) {}

/**
 * @brief Construct a new Tank object at specified position.
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 */
Tank::Tank(int x, int y) : position_(x, y) {}

/**
 * @brief Destroy the Tank object.
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position.
 * 
 * @param x New x-coordinate
 * @param y New y-coordinate
 */
void Tank::move(int x, int y) {
    position_.first = x;
    position_.second = y;
}

/**
 * @brief Get the current position of the tank.
 * 
 * @return Position as a pair of integers (x, y)
 */
std::pair<int, int> Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank's current position.
 * 
 * @param target_x Target x-coordinate for the projectile
 * @param target_y Target y-coordinate for the projectile
 * @return Pointer to the newly created projectile
 */
Projectile* Tank::fire(int target_x, int target_y) {
    // Calculate velocity towards target
    int vel_x = target_x - position_.first;
    int vel_y = target_y - position_.second;
    
    // Create and return new projectile
    return new Projectile(position_.first, position_.second, vel_x, vel_y);
}