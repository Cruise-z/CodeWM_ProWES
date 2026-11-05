#include "Projectile.h"
#include <cmath>

/**
 * @brief Constructs a new Projectile object.
 */
Projectile::Projectile()
    : x_(0.0),
      y_(0.0),
      direction_(0.0),
      speed_(2.0),
      active_(true) {}

/**
 * @brief Moves the projectile in the game world.
 * 
 * This method updates the projectile's position based on its current direction and speed.
 */
void Projectile::move() {
    if (!active_) {
        return;
    }
    
    // Update position based on direction and speed
    x_ += speed_ * cos(direction_ * M_PI / 180.0);
    y_ += speed_ * sin(direction_ * M_PI / 180.0);
}

/**
 * @brief Checks for collision with other game objects.
 * 
 * This method determines whether the projectile has collided with any obstacles or targets.
 * 
 * @return true if a collision occurred, false otherwise.
 */
bool Projectile::check_collision() {
    // For this simple implementation, we'll consider a collision
    // if the projectile has moved a certain distance or hits a boundary
    // In a more complex game, this would involve checking against other game objects
    
    // Simple collision detection: if projectile moves beyond a certain distance,
    // consider it a collision (e.g., hitting a wall or target)
    static const double MAX_DISTANCE = 100.0;
    static const double START_X = 0.0;
    static const double START_Y = 0.0;
    
    double distance = sqrt(pow(x_ - START_X, 2) + pow(y_ - START_Y, 2));
    
    if (distance > MAX_DISTANCE) {
        active_ = false;
        return true;
    }
    
    // For this basic implementation, let's simulate a collision
    // with a target at position (50, 50)
    static const double TARGET_X = 50.0;
    static const double TARGET_Y = 50.0;
    static const double COLLISION_THRESHOLD = 5.0;
    
    double target_distance = sqrt(pow(x_ - TARGET_X, 2) + pow(y_ - TARGET_Y, 2));
    
    if (target_distance < COLLISION_THRESHOLD) {
        active_ = false;
        return true;
    }
    
    return false;
}