#include "Projectile.h"
#include <iostream>

/**
 * @brief Construct a new Projectile object
 * 
 * Initializes the projectile at a given position with a direction.
 * 
 * @param x Initial x position
 * @param y Initial y position
 */
Projectile::Projectile(float x, float y) : x_(x), y_(y), active_(true) {
}

/**
 * @brief Destroy the Projectile object
 * 
 * Cleans up any resources held by the projectile.
 */
Projectile::~Projectile() {
}

/**
 * @brief Move the projectile
 * 
 * Updates the projectile's position based on its movement logic.
 */
void Projectile::move() {
    // Simple movement logic - move upward (positive y direction)
    y_ += kMovementSpeed;
    
    // For demonstration purposes, deactivate projectile after moving a certain distance
    // In a real implementation, this might be based on time or other factors
    if (y_ > 100.0f) {  // Example boundary condition
        active_ = false;
    }
}

/**
 * @brief Check for collisions with other objects
 * 
 * Determines if the projectile has collided with any other game objects.
 * 
 * @return true if collision occurred
 * @return false if no collision
 */
bool Projectile::check_collision() {
    // Simple collision detection logic - in a real game this would be more complex
    // For this example, we'll consider a collision if the projectile reaches a certain y position
    // or if it goes out of bounds
    if (y_ > 50.0f || !active_) {
        return true;  // Collision detected
    }
    
    return false;  // No collision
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
 * @brief Check if the projectile is active
 * 
 * @return true if the projectile is still active (not expired or hit)
 * @return false if the projectile has been destroyed
 */
bool Projectile::is_active() const {
    return active_;
}