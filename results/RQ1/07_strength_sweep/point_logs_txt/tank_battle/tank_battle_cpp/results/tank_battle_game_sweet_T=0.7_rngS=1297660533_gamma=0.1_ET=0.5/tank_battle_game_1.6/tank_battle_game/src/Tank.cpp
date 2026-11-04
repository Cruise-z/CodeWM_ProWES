#include "Tank.h"

/**
 * @brief Construct a new Tank object at default position (0, 0).
 */
Tank::Tank() : x_(0.0f), y_(0.0f), speed_(1.0f), direction_(0.0f) {}

/**
 * @brief Construct a new Tank object at specified position.
 * 
 * @param x The initial x-coordinate of the tank
 * @param y The initial y-coordinate of the tank
 */
Tank::Tank(float x, float y) : x_(x), y_(y), speed_(1.0f), direction_(0.0f) {}

/**
 * @brief Destroy the Tank object.
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank one step in its current direction.
 * 
 * This method updates the tank's position based on its movement logic.
 */
void Tank::move() {
    x_ += speed_ * cos(direction_);
    y_ += speed_ * sin(direction_);
}

/**
 * @brief Fire a projectile from the tank.
 * 
 * Creates and returns a new projectile with appropriate initial
 * position and velocity based on the tank's current state.
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create projectile at tank's position with velocity in tank's direction
    float proj_x = x_;
    float proj_y = y_;
    float proj_vel_x = speed_ * cos(direction_);
    float proj_vel_y = speed_ * sin(direction_);
    
    return new Projectile(proj_x, proj_y, proj_vel_x, proj_vel_y);
}

/**
 * @brief Get the current x-coordinate of the tank.
 * 
 * @return float The x-coordinate
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank.
 * 
 * @return float The y-coordinate
 */
float Tank::get_y() const {
    return y_;
}