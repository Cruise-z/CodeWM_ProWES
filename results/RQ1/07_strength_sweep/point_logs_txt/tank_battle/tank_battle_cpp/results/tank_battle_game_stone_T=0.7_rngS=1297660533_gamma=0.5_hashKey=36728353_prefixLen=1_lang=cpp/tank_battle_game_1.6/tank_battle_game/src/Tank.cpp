#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(int x, int y)
    : x_(x), y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param x New x-coordinate
 * @param y New y-coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @param target_x Target x-coordinate for the projectile
 * @param target_y Target y-coordinate for the projectile
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire(int target_x, int target_y) {
    return new Projectile(x_, y_, target_x, target_y);
}

/**
 * @brief Get the current x-coordinate of the tank
 * 
 * @return int Current x-coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank
 * 
 * @return int Current y-coordinate
 */
int Tank::get_y() const {
    return y_;
}