#include "Projectile.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param direction Direction in degrees (0 = right, 90 = up, 180 = left, 270 = down)
 * @param speed Speed in units per second
 */
Projectile::Projectile(float x, float y, float direction, float speed)
    : x_(x),
      y_(y),
      direction_(direction),
      speed_(speed) {
}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile based on its current direction and speed
 * 
 * This method updates the projectile's position based on its velocity and direction.
 */
void Projectile::move() {
    // Convert direction from degrees to radians
    const float rad = direction_ * M_PI / 180.0f;
    
    // Calculate the change in position using trigonometry
    const float delta_x = std::cos(rad) * speed_ * 0.1f; // Assuming 10 updates per second
    const float delta_y = std::sin(rad) * speed_ * 0.1f;
    
    // Update position
    x_ += delta_x;
    y_ += delta_y;
}

/**
 * @brief Check if the projectile collides with another object
 * 
 * @param other_x X coordinate of the other object
 * @param other_y Y coordinate of the other object
 * @param radius Radius of the other object for collision detection
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(float other_x, float other_y, float radius) const {
    // Calculate the distance between the projectile and the other object
    const float dx = x_ - other_x;
    const float dy = y_ - other_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Compare with the square of the sum of radii to avoid sqrt calculation
    const float radius_sum = 5.0f + radius; // Assuming projectile radius is 5.0
    const float radius_sum_squared = radius_sum * radius_sum;
    
    return distance_squared <= radius_sum_squared;
}

/**
 * @brief Get the current x coordinate
 * 
 * @return float X coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate
 * 
 * @return float Y coordinate
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Get the current direction
 * 
 * @return float Direction in degrees
 */
float Projectile::get_direction() const {
    return direction_;
}

/**
 * @brief Get the speed
 * 
 * @return float Speed in units per second
 */
float Projectile::get_speed() const {
    return speed_;
}