#include "Projectile.h"

/**
 * @brief Construct a new Projectile object.
 * 
 * @param x The initial x-coordinate of the projectile.
 * @param y The initial y-coordinate of the projectile.
 * @param dx The change in x per move (velocity).
 * @param dy The change in y per move (velocity).
 */
Projectile::Projectile(int x, int y, int dx, int dy) 
    : position_({x, y}), dx_(dx), dy_(dy) {}

/**
 * @brief Destroy the Projectile object.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile according to its velocity.
 */
void Projectile::move() {
    position_.x += dx_;
    position_.y += dy_;
}

/**
 * @brief Check if the projectile collides with another object.
 * 
 * @param other_x The x-coordinate of the other object.
 * @param other_y The y-coordinate of the other object.
 * @param radius The radius of the other object for collision detection.
 * @return True if collision occurs, false otherwise.
 */
bool Projectile::check_collision(int other_x, int other_y, int radius) const {
    // Simple circle-circle collision detection
    int dx = position_.x - other_x;
    int dy = position_.y - other_y;
    int distance_squared = dx * dx + dy * dy;
    int radius_squared = radius * radius;
    
    return distance_squared <= radius_squared;
}

/**
 * @brief Get the current position of the projectile.
 * 
 * @return A struct containing the x and y coordinates.
 */
Projectile::Position Projectile::get_position() const {
    return position_;
}