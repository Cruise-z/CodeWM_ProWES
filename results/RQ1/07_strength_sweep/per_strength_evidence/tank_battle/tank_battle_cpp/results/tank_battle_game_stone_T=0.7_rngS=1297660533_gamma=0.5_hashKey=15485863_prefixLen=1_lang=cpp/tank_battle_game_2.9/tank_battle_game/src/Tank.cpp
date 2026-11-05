#include "Tank.h"

/**
 * @brief Constructs a new Tank instance
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Moves the tank by a specified offset
 * 
 * @param dx Change in x-coordinate
 * @param dy Change in y-coordinate
 */
void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fires a projectile from the tank
 * 
 * @param direction_x Direction vector x-component
 * @param direction_y Direction vector y-component
 * @return True if successful, false otherwise
 */
bool Tank::fire(int direction_x, int direction_y) {
    // In a more complex implementation, this might create a projectile
    // For now, we'll just return true to indicate success
    return true;
}

/**
 * @brief Gets the current x-coordinate of the tank
 * 
 * @return Current x-coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank
 * 
 * @return Current y-coordinate
 */
int Tank::get_y() const {
    return y_;
}