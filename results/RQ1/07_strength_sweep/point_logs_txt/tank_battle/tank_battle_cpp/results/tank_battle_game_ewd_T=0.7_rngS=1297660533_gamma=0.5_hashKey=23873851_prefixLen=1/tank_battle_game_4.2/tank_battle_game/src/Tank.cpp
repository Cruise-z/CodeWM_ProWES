/*
 * Tank.cpp
 *
 * This file implements the Tank class which represents a tank entity
 * in the TankGame. It encapsulates the behavior of tank movement and firing.
 */

#include "Tank.h"

/**
 * Constructor for Tank
 */
Tank::Tank() {
    // Initialize tank properties with default values
    position_x_ = 0.0;
    position_y_ = 0.0;
    direction_ = 0.0;
    speed_ = 1.0;
}

/**
 * Destructor for Tank
 */
Tank::~Tank() {
    // No dynamic memory allocation in this implementation,
    // so nothing needs to be explicitly deleted
}

/**
 * Moves the tank
 *
 * This method updates the tank's position based on its current direction
 * and speed.
 */
void Tank::move() {
    // Update position based on direction and speed
    position_x_ += speed_ * cos(direction_);
    position_y_ += speed_ * sin(direction_);
}

/**
 * Fires a projectile
 *
 * This method creates and launches a projectile from the tank's position
 * in the tank's current direction.
 */
void Tank::fire() {
    // In a full implementation, this would create a new Projectile object
    // For now, we're just demonstrating the interface
    // The actual projectile creation would likely happen in GameEngine
}