/*
 * Projectile.cpp
 *
 * This file implements the Projectile class which represents a projectile
 * entity in the TankGame. It encapsulates the behavior of projectile movement
 * and collision detection.
 */

#include "Projectile.h"

/**
 * Constructor for Projectile
 */
Projectile::Projectile() {
    // Initialize projectile properties with default values
    position_x_ = 0.0;
    position_y_ = 0.0;
    velocity_x_ = 0.0;
    velocity_y_ = 0.0;
    active_ = false;
}

/**
 * Destructor for Projectile
 */
Projectile::~Projectile() {
    // No dynamic memory allocation in this implementation,
    // so nothing needs to be explicitly deleted
}

/**
 * Moves the projectile
 *
 * This method updates the projectile's position based on its current
 * velocity and direction.
 */
void Projectile::move() {
    // Update position based on velocity
    position_x_ += velocity_x_;
    position_y_ += velocity_y_;
    
    // Mark as inactive if it goes off-screen
    // (This is a simplified boundary check)
    if (position_x_ < 0 || position_x_ > 1000 || position_y_ < 0 || position_y_ > 1000) {
        active_ = false;
    }
}

/**
 * Checks for collisions
 *
 * This method determines if the projectile has collided with any game
 * entities or boundaries.
 */
void Projectile::check_collision() {
    // In a more complete implementation, this would check against:
    // - Tank entities
    // - Boundaries
    // - Other projectiles
    
    // For now, we'll just mark as inactive when moving outside bounds
    if (position_x_ < 0 || position_x_ > 1000 || position_y_ < 0 || position_y_ > 1000) {
        active_ = false;
    }
}