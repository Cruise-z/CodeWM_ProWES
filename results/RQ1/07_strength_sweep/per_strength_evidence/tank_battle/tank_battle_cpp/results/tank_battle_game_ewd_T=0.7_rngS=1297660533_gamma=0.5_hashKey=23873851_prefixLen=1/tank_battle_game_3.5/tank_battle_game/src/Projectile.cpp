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
 * Check for collision
 *
 * This method determines if the projectile has collided with any game objects.
 * 
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // In a more complete implementation, this would check against
    // game boundaries, tanks, or other obstacles
    // For now, it's a placeholder that always returns false
    return false;
}

/**
 * Set the projectile's position
 *
 * @param x X coordinate
 * @param y Y coordinate
 */
void Projectile::set_position(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * Set the projectile's velocity
 *
 * @param vx X velocity
 * @param vy Y velocity
 */
void Projectile::set_velocity(double vx, double vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

/**
 * Get the projectile's X coordinate
 *
 * @return X coordinate
 */
double Projectile::get_x() const {
    return x_;
}

/**
 * Get the projectile's Y coordinate
 *
 * @return Y coordinate
 */
double Projectile::get_y() const {
    return y_;
}