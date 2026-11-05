#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 * @param target_x The target x-coordinate
 * @param target_y The target y-coordinate
 */
Projectile::Projectile(int x, int y, int target_x, int target_y) 
    : x_(x), y_(y), target_x_(target_x), target_y_(target_y) {}

/**
 * @brief Moves the projectile towards its target.
 * 
 * Updates the projectile's position based on its trajectory.
 */
void Projectile::move() {
    // Calculate the distance to the target
    int dx = target_x_ - x_;
    int dy = target_y_ - y_;
    
    // Calculate the distance squared (avoiding sqrt for performance)
    int distance_squared = dx * dx + dy * dy;
    
    // If we've reached or passed the target, stop moving
    if (distance_squared <= SPEED_ * SPEED_) {
        x_ = target_x_;
        y_ = target_y_;
        return;
    }
    
    // Normalize direction vector
    double distance = std::sqrt(distance_squared);
    double normalized_dx = static_cast<double>(dx) / distance;
    double normalized_dy = static_cast<double>(dy) / distance;
    
    // Move towards target at fixed speed
    x_ += static_cast<int>(normalized_dx * SPEED_);
    y_ += static_cast<int>(normalized_dy * SPEED_);
}

/**
 * @brief Checks if the projectile collides with a tank.
 * 
 * @param tank The tank to check collision against
 * @return True if the projectile collides with the tank, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    int tank_x = tank.get_x();
    int tank_y = tank.get_y();
    
    // Simple distance-based collision detection
    int dx = x_ - tank_x;
    int dy = y_ - tank_y;
    int distance_squared = dx * dx + dy * dy;
    
    // Collision occurs if distance is less than or equal to 5 units
    return distance_squared <= 25;  // 5^2 = 25
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}