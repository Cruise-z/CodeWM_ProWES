#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 * @param target_x Target x-coordinate for the projectile
 * @param target_y Target y-coordinate for the projectile
 */
Projectile::Projectile(int x, int y, int target_x, int target_y)
    : x_(x), 
      y_(y), 
      target_x_(target_x), 
      target_y_(target_y),
      collided_(false) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile towards its target
 * 
 * Updates the projectile's position based on its trajectory
 */
void Projectile::move() {
    // Simple linear movement towards target
    // For simplicity, we'll move directly towards the target
    const int speed = 10;  // Pixels per move
    
    // Calculate direction vector
    int dx = target_x_ - x_;
    int dy = target_y_ - y_;
    
    // Normalize direction vector (simplified)
    if (dx != 0 || dy != 0) {
        int distance = abs(dx) + abs(dy);
        if (distance > 0) {
            x_ += (dx * speed) / distance;
            y_ += (dy * speed) / distance;
        }
    }
}

/**
 * @brief Check if the projectile has collided with its target
 * 
 * @return true if collision occurred
 * @return false if no collision occurred
 */
bool Projectile::check_collision() {
    // Collision occurs when projectile reaches target position
    // Using a small tolerance for floating point comparison
    const int tolerance = 5;
    
    if (abs(x_ - target_x_) <= tolerance && abs(y_ - target_y_) <= tolerance) {
        collided_ = true;
    }
    
    return collided_;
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