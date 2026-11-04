#include "Tank.h"
#include "Projectile.h"

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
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
 * @param new_x New x coordinate
 * @param new_y New y coordinate
 */
void Tank::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @param target_x Target x coordinate
 * @param target_y Target y coordinate
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire(int target_x, int target_y) {
    return new Projectile(x_, y_, target_x, target_y);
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