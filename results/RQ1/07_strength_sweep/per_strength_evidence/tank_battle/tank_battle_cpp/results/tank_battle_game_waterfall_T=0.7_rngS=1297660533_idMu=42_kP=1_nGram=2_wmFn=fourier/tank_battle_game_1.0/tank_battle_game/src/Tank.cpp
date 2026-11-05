#include "Tank.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank()
    : x_(0), y_(0) {}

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
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the tank's position directly
 * 
 * @param x X coordinate
 * @param y Y coordinate
 */
void Tank::set_position(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @param target_x Target x coordinate
 * @param target_y Target y coordinate
 * @return Projectile* Pointer to the fired projectile
 */
Projectile* Tank::fire(int target_x, int target_y) {
    // Create a new projectile at the tank's current position
    Projectile* projectile = new Projectile();
    projectile->set_position(x_, y_);
    
    // Move the projectile towards the target
    projectile->move(target_x, target_y);
    
    return projectile;
}

/**
 * @brief Get the tank's current x position
 * 
 * @return int Current x position
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the tank's current y position
 * 
 * @return int Current y position
 */
int Tank::get_y() const {
    return y_;
}