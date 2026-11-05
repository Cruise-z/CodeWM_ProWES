/*
 * Projectile.cpp
 *
 * This file implements the Projectile class which represents a projectile entity in the game
 * with movement and collision detection capabilities.
 */

#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object
 *
 * @param start_x Initial x-coordinate of the projectile
 * @param start_y Initial y-coordinate of the projectile
 * @param target_x X-coordinate of the target
 * @param target_y Y-coordinate of the target
 */
Projectile::Projectile(int start_x, int start_y, int target_x, int target_y) 
    : x_(start_x), y_(start_y), target_x_(target_x), target_y_(target_y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile along its trajectory
 *
 * This method updates the projectile's position based on its trajectory
 * towards the target position.
 */
void Projectile::move() {
    // Calculate direction vector
    int dx = target_x_ - x_;
    int dy = target_y_ - y_;
    
    // Calculate distance to target
    double distance = std::sqrt(dx * dx + dy * dy);
    
    // Normalize direction vector and scale by step size
    if (distance > 0) {
        double normalized_dx = dx / distance;
        double normalized_dy = dy / distance;
        
        x_ += static_cast<int>(normalized_dx * kStepSize);
        y_ += static_cast<int>(normalized_dy * kStepSize);
    }
}

/**
 * @brief Check if the projectile has collided with a target
 *
 * @param target Tank object to check collision against
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision(const Tank& target) const {
    // Simple collision detection: check if projectile is close enough to target
    int target_x = target.get_x();
    int target_y = target.get_y();
    
    // Define a collision threshold
    const int kCollisionThreshold = 2;
    
    int dx = x_ - target_x;
    int dy = y_ - target_y;
    double distance = std::sqrt(dx * dx + dy * dy);
    
    return distance <= kCollisionThreshold;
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