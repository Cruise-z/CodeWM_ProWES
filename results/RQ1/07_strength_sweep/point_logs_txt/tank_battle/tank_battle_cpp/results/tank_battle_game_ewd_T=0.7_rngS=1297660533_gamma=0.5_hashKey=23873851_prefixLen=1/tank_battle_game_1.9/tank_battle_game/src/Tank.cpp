#include "Tank.h"

/**
 * @brief Construct a new Tank object at origin
 */
Tank::Tank() : x_(0), y_(0) {}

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
Tank::~Tank() {}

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

/**
 * @brief Move the tank to a new position
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fire a projectile from the tank's position
 * 
 * @param dx Directional change in x
 * @param dy Directional change in y
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire(int dx, int dy) {
    return new Projectile(x_, y_, dx, dy);
}