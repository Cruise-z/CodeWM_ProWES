#include "Tank.h"

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank by specified deltas
 * 
 * @param dx Change in x coordinate
 * @param dy Change in y coordinate
 */
void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @param direction Direction of fire (0-360 degrees)
 * @return true if successfully fired
 * @return false otherwise
 */
bool Tank::fire(double direction) {
    // In a more complex implementation, this might involve
    // checking if the tank can fire (cooldown, ammo, etc.)
    // For now, we'll assume it always succeeds
    return true;
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return int Current x coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return int Current y coordinate
 */
int Tank::get_y() const {
    return y_;
}