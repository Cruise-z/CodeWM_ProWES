#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at a specified position.
 * 
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 */
Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {}

/**
 * @brief Destroy the Projectile object.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile according to its velocity.
 */
void Projectile::move() {
    y_ += kVelocityY_;
}

/**
 * @brief Check if the projectile collides with an object at given coordinates.
 * 
 * @param obj_x X-coordinate of the object to check collision with
 * @param obj_y Y-coordinate of the object to check collision with
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(float obj_x, float obj_y) const {
    // Simple collision detection: if projectile and object occupy the same position
    return (x_ == obj_x && y_ == obj_y);
}

/**
 * @brief Get the current x-coordinate of the projectile.
 * 
 * @return float Current x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile.
 * 
 * @return float Current y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}