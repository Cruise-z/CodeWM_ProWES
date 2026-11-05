#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object at origin (0, 0)
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 */
Tank::Tank(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current X coordinate of the tank
 * 
 * @return int Current X coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current Y coordinate of the tank
 * 
 * @return int Current Y coordinate
 */
int Tank::get_y() const {
    return y_;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @param target_x Target X coordinate
 * @param target_y Target Y coordinate
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire(int target_x, int target_y) {
    return new Projectile(x_, y_, target_x, target_y);
}