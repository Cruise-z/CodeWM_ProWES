#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object at the origin with zero velocity.
 */
Projectile::Projectile() : x_(0.0f), y_(0.0f), vx_(0.0f), vy_(0.0f) {}

/**
 * @brief Constructs a new Projectile object at the specified position with specified velocity.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 * @param vx The x-component of the projectile's velocity
 * @param vy The y-component of the projectile's velocity
 */
Projectile::Projectile(float x, float y, float vx, float vy) 
    : x_(x), y_(y), vx_(vx), vy_(vy) {}

/**
 * @brief Moves the projectile according to its velocity.
 */
void Projectile::move() {
    x_ += vx_;
    y_ += vy_;
}

/**
 * @brief Checks if this projectile collides with another projectile.
 * 
 * @param other The other projectile to check collision with
 * @return true if the projectiles collide, false otherwise
 */
bool Projectile::check_collision(const Projectile& other) const {
    return (x_ == other.x_) && (y_ == other.y_);
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate of the projectile
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate of the projectile
 */
float Projectile::get_y() const {
    return y_;
}