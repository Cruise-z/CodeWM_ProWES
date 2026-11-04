#include "Tank.h"

/**
 * @brief Construct a new Tank object at origin (0, 0)
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current x position of the tank
 * 
 * @return int The x coordinate
 */
int Tank::get_position_x() const {
    return x_;
}

/**
 * @brief Get the current y position of the tank
 * 
 * @return int The y coordinate
 */
int Tank::get_position_y() const {
    return y_;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @return true if successfully fired
 * @return false otherwise
 */
bool Tank::fire() {
    // In a real implementation, this might involve more complex logic
    // For now, we'll just return true to indicate successful firing
    return true;
}