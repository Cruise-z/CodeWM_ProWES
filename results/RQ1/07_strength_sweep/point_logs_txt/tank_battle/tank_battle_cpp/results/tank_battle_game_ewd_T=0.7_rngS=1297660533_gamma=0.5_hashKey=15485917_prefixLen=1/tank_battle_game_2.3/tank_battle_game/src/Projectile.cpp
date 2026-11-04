/*
 * Projectile.cpp
 *
 * This file implements the Projectile class, which represents a projectile
 * entity in the TankGame.
 */

#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object
 *
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 * @param target_x Target x-coordinate for the projectile to move towards
 * @param target_y Target y-coordinate for the projectile to move towards
 */
Projectile::Projectile(int x, int y, int target_x, int target_y)
    : x_(x), y_(y), target_x_(target_x), target_y_(target_y), speed_(5) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile towards its target
 *
 * Updates the projectile's position based on its velocity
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
 * @return Current x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 *
 * @return Current y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}

/**
 * @brief Check if the projectile collides with a tank
 *
 * @param tank The tank to check collision against
 * @return True if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    int tank_x = tank.get_x();
    int tank_y = tank.get_y();
    
    // Calculate distance between projectile and tank
    int dx = x_ - tank_x;
    int dy = y_ - tank_y;
    double distance = std::sqrt(dx * dx + dy * dy);
    
    // Check if distance is less than collision threshold
    return distance <= kCollisionThreshold;
}