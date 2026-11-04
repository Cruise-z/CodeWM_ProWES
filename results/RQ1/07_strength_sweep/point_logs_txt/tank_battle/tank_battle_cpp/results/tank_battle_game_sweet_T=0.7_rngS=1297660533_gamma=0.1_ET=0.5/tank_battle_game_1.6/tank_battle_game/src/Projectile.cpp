#include "Projectile.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object at default position (0, 0) with default velocity (0, 0).
 */
Projectile::Projectile() : x_(0.0f), y_(0.0f), vel_x_(0.0f), vel_y_(0.0f) {}

/**
 * @brief Construct a new Projectile object at specified position with specified velocity.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 * @param vel_x The x-component of the projectile's velocity
 * @param vel_y The y-component of the projectile's velocity
 */
Projectile::Projectile(float x, float y, float vel_x, float vel_y) 
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {}

/**
 * @brief Destroy the Projectile object.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile one step based on its velocity.
 * 
 * This method updates the projectile's position based on its velocity.
 */
void Projectile::move() {
    x_ += vel_x_;
    y_ += vel_y_;
}

/**
 * @brief Check if this projectile collides with another projectile.
 * 
 * @param other The other projectile to check collision with
 * @return true if the projectiles collide, false otherwise
 */
bool Projectile::check_collision(const Projectile& other) const {
    // Simple collision detection based on position comparison
    // For a more realistic game, this could be based on distance or bounding boxes
    const float epsilon = 0.1f;  // Small threshold for collision detection
    
    float dx = x_ - other.x_;
    float dy = y_ - other.y_;
    float distance_squared = dx * dx + dy * dy;
    
    // If distance is less than threshold, consider them colliding
    return distance_squared < epsilon * epsilon;
}

/**
 * @brief Get the current x-coordinate of the projectile.
 * 
 * @return float The x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile.
 * 
 * @return float The y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}