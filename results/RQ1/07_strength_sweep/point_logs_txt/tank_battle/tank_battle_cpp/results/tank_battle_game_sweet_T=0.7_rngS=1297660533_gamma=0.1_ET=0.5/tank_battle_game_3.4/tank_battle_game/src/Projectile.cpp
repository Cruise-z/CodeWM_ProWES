#include "Projectile.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object at default position (0, 0) with default velocity (0, 0)
 */
Projectile::Projectile()
    : x_(0.0f), y_(0.0f), vel_x_(0.0f), vel_y_(0.0f) {}

/**
 * @brief Construct a new Projectile object at specified position with specified velocity
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param vel_x Velocity in x direction
 * @param vel_y Velocity in y direction
 */
Projectile::Projectile(float x, float y, float vel_x, float vel_y)
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile one step based on its velocity
 * 
 * This method updates the projectile's position based on its current velocity.
 */
void Projectile::move() {
    x_ += vel_x_;
    y_ += vel_y_;
}

/**
 * @brief Check if this projectile collides with another projectile
 * 
 * @param other The other projectile to check collision with
 * @return true if the projectiles collide, false otherwise
 */
bool Projectile::check_collision(const Projectile& other) const {
    // Simple collision detection based on position comparison
    // For a more sophisticated implementation, consider using distance calculation
    return (x_ == other.x_ && y_ == other.y_);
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