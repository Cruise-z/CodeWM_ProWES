/*
 * Projectile.cpp
 *
 * This file implements the Projectile class which represents a projectile
 * entity in the TankGame. It handles projectile movement and collision detection.
 */

#include "Projectile.h"
#include <cmath>

/**
 * Constructor for Projectile
 *
 * Initializes the projectile with default position, velocity, and state.
 */
Projectile::Projectile() {
    x_position_ = 0.0f;
    y_position_ = 0.0f;
    velocity_x_ = 0.0f;
    velocity_y_ = 0.0f;
    active_ = false;
}

/**
 * Destructor for Projectile
 *
 * Cleans up any resources used by the projectile.
 */
Projectile::~Projectile() {
    // No dynamic memory allocation in this simple implementation
    // But kept for consistency and future extensibility
}

/**
 * Move the projectile
 *
 * This method updates the projectile's position based on its current
 * velocity and direction.
 */
void Projectile::move() {
    if (active_) {
        // Update position based on velocity
        x_position_ += velocity_x_;
        y_position_ += velocity_y_;
    }
}

/**
 * Check for collisions
 *
 * This method detects if the projectile has collided with any game objects
 * such as tanks or obstacles.
 */
void Projectile::check_collision() {
    // In a more complete implementation, this would check for collisions
    // with tanks, obstacles, or boundaries and handle accordingly
    // For now, we'll just mark the projectile as inactive after checking
    active_ = false;
}