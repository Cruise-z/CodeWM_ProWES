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
 * @brief Construct a new Projectile object
 * 
 * @param start_x Initial x-coordinate of the projectile
 * @param start_y Initial y-coordinate of the projectile
 * @param target_x X-coordinate of the target
 * @param target_y Y-coordinate of the target
 */
Projectile::Projectile(int start_x, int start_y, int target_x, int target_y) 
    : x_(start_x), 
      y_(start_y), 
      target_x_(target_x), 
      target_y_(target_y),
      speed_(5) {  // Set default speed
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
    
    // Normalize direction vector and scale by speed
    if (distance > 0) {
        double normalized_dx = dx / distance;
        double normalized_dy = dy / distance;
        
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
bool Projectile::check_collision(const class Tank& target) const {
    // Simple collision detection: check if projectile is close enough to tank
    int target_x = target.get_x();
    int target_y = target.get_y();
    
    // Define collision threshold
    const int collision_threshold = 5;
    
    int dx = x_ - target_x;
    int dy = y_ - target_y;
    double distance = std::sqrt(dx * dx + dy * dy);
    
    return distance <= collision_threshold;
}