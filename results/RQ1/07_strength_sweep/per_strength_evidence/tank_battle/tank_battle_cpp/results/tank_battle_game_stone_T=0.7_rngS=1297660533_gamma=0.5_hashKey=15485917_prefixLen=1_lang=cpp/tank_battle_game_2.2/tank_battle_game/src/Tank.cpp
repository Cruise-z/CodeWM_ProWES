/*
 * Tank.cpp
 * 
 * This file implements the Tank class which represents a tank entity in the game.
 * It encapsulates the behavior of tank movement and firing.
 */

#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Construct a new Tank object
 */
Tank::Tank() {
    // Constructor implementation
}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() {
    // Destructor implementation
}

/**
 * @brief Move the tank
 * 
 * This method implements the tank's movement logic.
 */
void Tank::move() {
    // Tank movement logic would go here
    // For now, keeping it simple as per the interface design
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method creates and returns a new projectile fired from the tank.
 * @return std::unique_ptr<Projectile> Pointer to the newly created projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    // Create and return a new projectile
    return std::make_unique<Projectile>();
}