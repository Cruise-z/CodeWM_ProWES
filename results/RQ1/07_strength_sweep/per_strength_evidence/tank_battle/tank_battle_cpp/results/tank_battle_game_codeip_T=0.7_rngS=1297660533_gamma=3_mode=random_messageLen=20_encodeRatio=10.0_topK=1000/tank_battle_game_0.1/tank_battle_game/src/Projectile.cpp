#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x The initial x coordinate
 * @param y The initial y coordinate
 */
Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile according to its velocity
 * 
 * This method updates the projectile's position based on its internal velocity.
 */
void Projectile::move() {
    y_ += kVelocityY_;
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return float The x coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return float The y coordinate
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Check if the projectile collides with an object at given coordinates
 * 
 * @param obj_x The x coordinate of the object to check against
 * @param obj_y The y coordinate of the object to check against
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(float obj_x, float obj_y) const {
    // Simple point-to-point collision detection
    return (x_ == obj_x && y_ == obj_y);
}