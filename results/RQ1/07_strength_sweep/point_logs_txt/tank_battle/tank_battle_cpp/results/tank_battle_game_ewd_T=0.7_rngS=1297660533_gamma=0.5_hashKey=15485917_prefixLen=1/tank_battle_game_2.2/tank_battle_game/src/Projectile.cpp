/*
 * Projectile.cpp
 * 
 * This file implements the Projectile class which represents a projectile entity in the game.
 * It encapsulates the behavior of projectile movement and collision detection.
 */

#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object at the specified position
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 * @param target_x Target x-coordinate
 * @param target_y Target y-coordinate
 */
Projectile::Projectile(int x, int y, int target_x, int target_y)
    : x_(x), y_(y), target_x_(target_x), target_y_(target_y) {
}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile towards its target
 */
void Projectile::move() {
    // Calculate direction vector
    int dx = target_x_ - x_;
    int dy = target_y_ - y_;
    
    // Calculate distance to target
    double distance = std::sqrt(dx * dx + dy * dy);
    
    // Normalize direction vector and move
    if (distance > 0) {
        x_ += static_cast<int>(dx * SPEED_ / distance);
        y_ += static_cast<int>(dy * SPEED_ / distance);
    }
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return int Current x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return int Current y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}

/**
 * @brief Check if the projectile has collided with a target
 * 
 * @param target The target tank to check collision against
 * @return true If collision occurred
 * @return false If no collision occurred
 */
bool Projectile::check_collision(const Tank& target) const {
    // Simple distance-based collision detection
    int dx = x_ - target.get_x();
    int dy = y_ - target.get_y();
    double distance = std::sqrt(dx * dx + dy * dy);
    
    // Consider collision if distance is less than a threshold (e.g., 5 units)
    return distance < 5.0;
}