/*
 * Tank.cpp
 *
 * This file implements the Tank class which represents a tank entity
 * in the TankGame. It handles tank movement and firing behavior.
 */

#include "Tank.h"

/**
 * Constructor for Tank
 *
 * Initializes the tank with default position and state.
 */
Tank::Tank() {
    // Initialize tank properties with default values
    x_position_ = 0.0f;
    y_position_ = 0.0f;
    direction_ = 0.0f;
    speed_ = 1.0f;
}

/**
 * Destructor for Tank
 *
 * Cleans up any resources used by the tank.
 */
Tank::~Tank() {
    // No dynamic memory allocation in this simple implementation
    // But kept for consistency and future extensibility
}

/**
 * Move the tank
 *
 * This method updates the tank's position based on its current direction
 * and speed.
 */
void Tank::move() {
    // Update position based on direction and speed
    x_position_ += speed_ * cos(direction_);
    y_position_ += speed_ * sin(direction_);
}

/**
 * Fire a projectile
 *
 * This method creates and launches a projectile from the tank's position
 * in the tank's current direction.
 */
void Tank::fire() {
    // In a more complete implementation, this would create a new Projectile
    // object and set its initial position and direction based on the tank's state
    // For now, we're just marking that a fire event occurred
}