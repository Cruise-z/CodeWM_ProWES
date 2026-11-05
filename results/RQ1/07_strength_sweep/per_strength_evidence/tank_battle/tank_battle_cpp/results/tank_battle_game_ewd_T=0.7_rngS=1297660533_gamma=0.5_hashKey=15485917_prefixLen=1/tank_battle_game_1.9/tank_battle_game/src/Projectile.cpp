/*
 * Projectile.cpp
 *
 * This source file implements the Projectile class, which represents a projectile
 * entity in the TankGame. It encapsulates the behavior of projectile movement
 * and collision detection.
 */

#include "Projectile.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 * @param target_x Target x-coordinate for the projectile
 * @param target_y Target y-coordinate for the projectile
 */
Projectile::Projectile(int x, int y, int target_x, int target_y)
    : x_(x), y_(y), target_x_(target_x), target_y_(target_y), speed_(5) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile along its trajectory
 */
void Projectile::move() {
    // Calculate direction vector
    int dx = target_x_ - x_;
    int dy = target_y_ - y_;
    
    // Calculate distance to target
    double distance = std::sqrt(dx * dx + dy * dy);
    
    // Normalize direction vector
    if (distance > 0) {
        double normalized_dx = dx / distance;
        double normalized_dy = dy / distance;
        
        // Move projectile towards target
        x_ += static_cast<int>(normalized_dx * speed_);
        y_ += static_cast<int>(normalized_dy * speed_);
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
 * @brief Check if the projectile has collided with a target tank
 * 
 * @param target Tank to check collision against
 * @return true If collision occurred
 * @return false If no collision occurred
 */
bool Projectile::check_collision(const Tank& target) const {
    // Simple distance-based collision detection
    int dx = x_ - target.get_x();
    int dy = y_ - target.get_y();
    double distance = std::sqrt(dx * dx + dy * dy);
    
    // Collision occurs if distance is less than a threshold (e.g., 10 units)
    return distance < 10.0;
}