#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile()
    : x_position_(0.0f),
      y_position_(0.0f),
      speed_(10.0f),
      is_active_(false) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * This method updates the projectile's position based on its movement logic.
 */
void Projectile::move() {
    // Example movement logic - moving upward
    if (is_active_) {
        y_position_ += speed_;
    }
}

/**
 * @brief Check for collision with another entity
 * 
 * This method determines whether the projectile has collided with the specified entity.
 * 
 * @param other The entity to check collision against
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision(const Tank& other) {
    // Simple collision detection: check if projectile is near the tank
    // In a real implementation, this would use more sophisticated collision detection
    const float tank_x = 0.0f;  // Simplified - in reality this would come from tank
    const float tank_y = 0.0f;  // Simplified - in reality this would come from tank
    
    const float distance_squared = (x_position_ - tank_x) * (x_position_ - tank_x) + 
                                   (y_position_ - tank_y) * (y_position_ - tank_y);
    
    // Collision threshold (simplified distance check)
    const float collision_threshold_squared = 50.0f * 50.0f;
    
    return distance_squared <= collision_threshold_squared && is_active_;
}