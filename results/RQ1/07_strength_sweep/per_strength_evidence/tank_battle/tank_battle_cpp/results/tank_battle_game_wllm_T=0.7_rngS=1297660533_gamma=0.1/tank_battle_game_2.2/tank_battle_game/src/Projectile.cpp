#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at the specified position
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 * @param velocity_x X-component of the projectile's velocity
 * @param velocity_y Y-component of the projectile's velocity
 */
Projectile::Projectile(float x, float y, float velocity_x, float velocity_y) 
    : x_(x), y_(y), velocity_x_(velocity_x), velocity_y_(velocity_y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile according to its velocity
 * 
 * Updates the projectile's position based on its current velocity.
 */
void Projectile::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

/**
 * @brief Check if this projectile collides with another projectile
 * 
 * @param other The other projectile to check collision against
 * @return true if the projectiles collide, false otherwise
 */
bool Projectile::check_collision(const Projectile& other) const {
    // Simple collision detection based on position equality
    return (x_ == other.x_) && (y_ == other.y_);
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return float The x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return float The y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}