#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 * @param target_x The target x-coordinate for the projectile
 * @param target_y The target y-coordinate for the projectile
 */
Projectile::Projectile(int x, int y, int target_x, int target_y) 
    : x_(x), y_(y), target_x_(target_x), target_y_(target_y) {}

/**
 * @brief Moves the projectile towards its target.
 * 
 * Updates the projectile's position based on its velocity and target.
 */
void Projectile::move() {
    // Calculate the distance to the target
    int dx = target_x_ - x_;
    int dy = target_y_ - y_;
    
    // Normalize the direction vector
    int distance = abs(dx) + abs(dy);
    
    if (distance > 0) {
        // Move towards the target at a constant speed
        x_ += (dx * SPEED_) / distance;
        y_ += (dy * SPEED_) / distance;
    }
}

/**
 * @brief Checks if this projectile collides with a given tank.
 * 
 * @param tank The tank to check collision against
 * @return true if the projectile collides with the tank, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate of the projectile
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate of the projectile
 */
int Projectile::get_y() const {
    return y_;
}