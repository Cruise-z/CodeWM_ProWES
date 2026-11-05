#include "Projectile.h"
#include "Tank.h"

/**
 * @brief Constructs a new Projectile object at the specified position and velocity.
 * 
 * @param x The initial x-coordinate of the projectile.
 * @param y The initial y-coordinate of the projectile.
 * @param dx The change in x-coordinate per movement.
 * @param dy The change in y-coordinate per movement.
 */
Projectile::Projectile(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Moves the projectile by its velocity.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Checks if this projectile collides with a given tank.
 * 
 * @param tank The tank to check collision against.
 * @return true if collision occurs, false otherwise.
 */
bool Projectile::check_collision(const Tank& tank) const {
    float tank_x = tank.get_x();
    float tank_y = tank.get_y();
    
    // Calculate the distance between projectile and tank centers
    float dx = x_ - tank_x;
    float dy = y_ - tank_y;
    float distance_squared = dx * dx + dy * dy;
    
    // Compare with the sum of radii squared (1.0f + 1.0f)^2 = 4.0f
    // Using squared distance avoids expensive sqrt operation
    return distance_squared <= (kRadius_ + 1.0f) * (kRadius_ + 1.0f);
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate.
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate.
 */
float Projectile::get_y() const {
    return y_;
}