#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * Initializes the projectile at a given position with a direction.
 * 
 * @param x Initial x position
 * @param y Initial y position
 * @param dx Directional change in x
 * @param dy Directional change in y
 */
Projectile::Projectile(float x, float y, float dx, float dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy), active_(true) {
    // Normalize direction vector
    float length = sqrt(dx_ * dx_ + dy_ * dy_);
    if (length > 0.0f) {
        dx_ = (dx_ / length) * kMovementSpeed;
        dy_ = (dy_ / length) * kMovementSpeed;
    } else {
        dx_ = kMovementSpeed;
        dy_ = 0.0f;
    }
}

/**
 * @brief Destroy the Projectile object
 * 
 * Cleans up any resources held by the projectile.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * Updates the projectile's position based on its velocity.
 */
void Projectile::move() {
    if (!active_) return;
    
    x_ += dx_;
    y_ += dy_;
    
    // Check if projectile is out of bounds
    if (x_ < 0 || x_ > kScreenBoundary || y_ < 0 || y_ > kScreenBoundary) {
        active_ = false;
    }
}

/**
 * @brief Check for collision with a tank
 * 
 * Determines if the projectile has collided with a tank at the given position.
 * 
 * @param tank_x X position of the tank
 * @param tank_y Y position of the tank
 * @return true if collision occurred
 * @return false if no collision
 */
bool Projectile::check_collision(float tank_x, float tank_y) const {
    if (!active_) return false;
    
    // Simple distance-based collision detection
    float dx = x_ - tank_x;
    float dy = y_ - tank_y;
    float distance_squared = dx * dx + dy * dy;
    
    // Assume tank radius is 20 units for collision detection
    static constexpr float kTankRadius = 20.0f;
    static constexpr float kCollisionDistanceSquared = kTankRadius * kTankRadius;
    
    return distance_squared <= kCollisionDistanceSquared;
}

/**
 * @brief Get the projectile's current x position
 * 
 * @return float The x coordinate of the projectile's position
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the projectile's current y position
 * 
 * @return float The y coordinate of the projectile's position
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Check if the projectile is still active
 * 
 * A projectile is considered inactive when it goes off-screen or
 * has hit a target.
 * 
 * @return true if the projectile is still active
 * @return false if the projectile is inactive
 */
bool Projectile::is_active() const {
    return active_;
}