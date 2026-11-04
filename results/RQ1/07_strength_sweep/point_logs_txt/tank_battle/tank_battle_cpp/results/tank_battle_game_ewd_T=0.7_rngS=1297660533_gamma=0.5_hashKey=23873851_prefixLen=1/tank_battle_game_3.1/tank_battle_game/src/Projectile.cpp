/*
 * Projectile.cpp
 * 
 * This file implements the Projectile class which represents a projectile entity in the game.
 * The projectile moves and checks for collisions with other entities.
 */

#include "Projectile.h"

/**
 * Constructor for Projectile
 */
Projectile::Projectile() : x_(0.0), y_(0.0), velocity_x_(0.0), velocity_y_(0.0) {}

/**
 * Destructor for Projectile
 */
Projectile::~Projectile() {}

/**
 * Move the projectile
 * 
 * This method updates the projectile's position based on its movement logic.
 */
void Projectile::move() {
    // Update position based on velocity
    x_ += velocity_x_;
    y_ += velocity_y_;
}

/**
 * Check for collisions
 * 
 * This method checks if the projectile has collided with any other entity.
 * Returns true if a collision occurred, false otherwise.
 */
bool Projectile::check_collision() {
    // In a more complex implementation, this would check against other game objects
    // For now, we'll simulate a collision condition
    // For example, if the projectile goes off-screen or hits a target
    // This is a simplified implementation for demonstration
    
    // Simple collision detection - if projectile goes beyond screen bounds
    // In a real game, this would check against tanks, walls, etc.
    const float screen_width = 800.0f;
    const float screen_height = 600.0f;
    
    if (x_ < 0 || x_ > screen_width || y_ < 0 || y_ > screen_height) {
        return true; // Collision with screen boundary
    }
    
    // For now, we'll return false to indicate no collision
    // In a more complete implementation, this would check against actual targets
    return false;
}

// Additional helper methods for projectile configuration
void Projectile::set_position(float x, float y) {
    x_ = x;
    y_ = y;
}

void Projectile::set_velocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}