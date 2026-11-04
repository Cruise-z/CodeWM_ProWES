#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object
 * 
 * Initializes the projectile with default position and state.
 */
Projectile::Projectile() 
    : x_(0), 
      y_(0), 
      direction_(0), 
      speed_(5), 
      active_(false) {}

/**
 * @brief Moves the projectile
 * 
 * Updates the projectile's position based on its current direction
 * and speed.
 */
void Projectile::move() {
    // Only move if the projectile is active
    if (!active_) {
        return;
    }
    
    // Update position based on direction and speed
    switch (direction_) {
        case 0:  // North
            y_ += speed_;
            break;
        case 90: // East
            x_ += speed_;
            break;
        case 180: // South
            y_ -= speed_;
            break;
        case 270: // West
            x_ -= speed_;
            break;
        default:
            // For diagonal directions, move both x and y
            // Simplified diagonal movement calculation
            float radians = direction_ * 3.14159f / 180.0f;
            x_ += static_cast<int>(speed_ * cos(radians));
            y_ += static_cast<int>(speed_ * sin(radians));
            break;
    }
}

/**
 * @brief Checks for collision with other game objects
 * 
 * Determines whether the projectile has collided with any obstacles
 * or targets in the game world.
 * 
 * @return true if a collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // For simplicity in this exercise, assume collision happens
    // when projectile moves beyond a certain boundary
    // In a full implementation, this would check against other game objects
    
    // Example collision condition: projectile moved too far
    const int MAX_DISTANCE = 100;
    int distance_squared = x_ * x_ + y_ * y_;
    
    // If projectile has moved beyond max distance, consider it a collision
    if (distance_squared > MAX_DISTANCE * MAX_DISTANCE) {
        return true;
    }
    
    // For now, return false to indicate no collision (unless modified by tests)
    return false;
}