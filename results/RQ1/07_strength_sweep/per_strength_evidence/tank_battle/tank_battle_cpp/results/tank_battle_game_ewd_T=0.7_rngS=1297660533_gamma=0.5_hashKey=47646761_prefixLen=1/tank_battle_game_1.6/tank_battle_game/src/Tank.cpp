#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object
 * 
 * @param x Initial x position
 * @param y Initial y position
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
 * @param x New x position
 * @param y New y position
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fire a projectile from the tank's position
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    return new Projectile(x_, y_);
}

/**
 * @brief Get the current x position of the tank
 * 
 * @return int X position
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y position of the tank
 * 
 * @return int Y position
 */
int Tank::get_y() const {
    return y_;
}